package it.unirc.pwm.circolo.action;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.CampoDAO;
import it.unirc.pwm.circolo.dao.CampoDAOHibernateImpl;
import it.unirc.pwm.circolo.dao.GiocatoreDAOHibernateImpl;
import it.unirc.pwm.circolo.dao.PrenotazioneDAO;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOHibernateImpl;
import it.unirc.pwm.circolo.model.Campo;
import it.unirc.pwm.circolo.model.CampoPadel;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.model.Prenotazione;

public class PrenotaAction extends ActionSupport {

	// valori che arrivano dal form
	private int id; // prenotazione da modificare (0 = nuova)
	private int idCampo;
	private String data;
	private String ora;
	private int durata;
	private int idGiocatore; // solo per l'admin (0 = ospite)
	private String nomeOspite;
	private String telefonoOspite;
	private int postiLiberi; // 0 = al completo, 1-3 = partita aperta (solo padel)

	// valori che servono alle JSP
	private List<Campo> campi;
	private List<Giocatore> giocatori;
	private Prenotazione prenotazione;

	// 1. mostra il form
	public String form() {
		if (giocatoreLoggato() == null && !adminLoggato())
			return LOGIN;
		caricaMenu();

		if (id > 0) {
			Prenotazione p = new PrenotazioneDAOHibernateImpl().getPrenotazione(id);
			if (puoModificare(p)) { // PROPRIA: admin, oppure prenotazione del giocatore
				idCampo = p.getCampo().getId();
				data = p.getData().toString();
				ora = p.getOraInizio().toString();
				durata = p.getDurata();
				if (p.getOrganizzatore() != null)
					idGiocatore = p.getOrganizzatore().getId();
				nomeOspite = p.getNomeOspite();
				telefonoOspite = p.getTelefonoOspite();
				postiLiberi = p.getPostiLiberi();
			} else {
				id = 0; // PROPRIA: non è sua, si apre un form vuoto
			}
		}
		return INPUT;
	}

	// 2. elabora il form
	@Override
	public String execute() {
		Giocatore giocatore = giocatoreLoggato();
		boolean admin = adminLoggato();
		if (giocatore == null && !admin)
			return LOGIN;

		caricaMenu();

		if (data == null || data.isEmpty()) {
			addActionError("Scegli una data");
			return INPUT;
		}

		CampoDAO campoDao = new CampoDAOHibernateImpl();
		PrenotazioneDAO prenotazioneDao = new PrenotazioneDAOHibernateImpl();

		// PROPRIA: si modifica solo se è permesso, altrimenti si tratta come nuova
		Prenotazione esistente = null;
		if (id > 0) {
			esistente = prenotazioneDao.getPrenotazione(id);
			if (!puoModificare(esistente)) {
				esistente = null;
				id = 0;
			}
		}

		Campo campo = campoDao.getCampo(idCampo);
		LocalDate giorno = LocalDate.parse(data);
		LocalTime inizio = LocalTime.parse(ora);

		if (LocalDateTime.of(giorno, inizio).isBefore(LocalDateTime.now())) {
			addActionError("Non puoi prenotare nel passato");
			return INPUT;
		}

		if (!campo.apertoIl(giorno)) {
			addActionError("Il campo è chiuso in quel giorno: " + campo.getMotivoChiusura());
			return INPUT;
		}

		if (!prenotazioneDao.campoLibero(campo, giorno, inizio, durata, id)) {
			addActionError("Il campo è già occupato in quell'orario");
			return INPUT;
		}

		boolean modifica = (esistente != null);
		if (modifica)
			prenotazione = esistente;
		else
			prenotazione = new Prenotazione();

		// a chi è intestata
		if (admin) {
			if (idGiocatore > 0) {
				prenotazione.setOrganizzatore(new GiocatoreDAOHibernateImpl().getGiocatore(idGiocatore));
				prenotazione.setNomeOspite(null);
				prenotazione.setTelefonoOspite(null);
			} else {
				if (nomeOspite == null || nomeOspite.isEmpty()) {
					addActionError("Scegli un giocatore o scrivi il nome dell'ospite");
					return INPUT;
				}
				prenotazione.setOrganizzatore(null);
				prenotazione.setNomeOspite(nomeOspite);
				prenotazione.setTelefonoOspite(telefonoOspite);
			}
		} else {
			prenotazione.setOrganizzatore(giocatore);
		}

		prenotazione.setCampo(campo);
		prenotazione.setData(giorno);
		prenotazione.setOraInizio(inizio);
		prenotazione.setDurata(durata);
		if (durata == 60)
			prenotazione.setPrezzo(campo.getTariffa60());
		else
			prenotazione.setPrezzo(campo.getTariffa90());

		// partita aperta: solo per il padel, sul tennis si ignora
		if (campo instanceof CampoPadel)
			prenotazione.setPostiLiberi(postiLiberi);
		else
			prenotazione.setPostiLiberi(0);

		if (modifica)
			prenotazioneDao.aggiornaPrenotazione(prenotazione);
		else
			prenotazioneDao.salvaPrenotazione(prenotazione);
		return SUCCESS;
	}

	// PROPRIA: chi può modificare questa prenotazione?
	private boolean puoModificare(Prenotazione p) {
		if (p == null)
			return false;
		if (adminLoggato())
			return true;
		Giocatore g = giocatoreLoggato();
		return g != null && p.getOrganizzatore() != null && p.getOrganizzatore().getId() == g.getId();
	}

	private void caricaMenu() {
		campi = new CampoDAOHibernateImpl().getCampi();
		if (adminLoggato())
			giocatori = new GiocatoreDAOHibernateImpl().getGiocatori();
	}

	private Giocatore giocatoreLoggato() {
		return (Giocatore) ActionContext.getContext().getSession().get("giocatore");
	}

	private boolean adminLoggato() {
		return ActionContext.getContext().getSession().get("admin") != null;
	}

	public List<String> getOrari() {
		List<String> orari = new ArrayList<>();
		for (LocalTime t = LocalTime.of(9, 0); !t.isAfter(LocalTime.of(21, 0)); t = t.plusMinutes(30))
			orari.add(t.toString());
		return orari;
	}

	public List<Campo> getCampi() {
		return campi;
	}

	public List<Giocatore> getGiocatori() {
		return giocatori;
	}

	public Prenotazione getPrenotazione() {
		return prenotazione;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getIdCampo() {
		return idCampo;
	}

	public void setIdCampo(int idCampo) {
		this.idCampo = idCampo;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public String getOra() {
		return ora;
	}

	public void setOra(String ora) {
		this.ora = ora;
	}

	public int getDurata() {
		return durata;
	}

	public void setDurata(int durata) {
		this.durata = durata;
	}

	public int getIdGiocatore() {
		return idGiocatore;
	}

	public void setIdGiocatore(int idGiocatore) {
		this.idGiocatore = idGiocatore;
	}

	public String getNomeOspite() {
		return nomeOspite;
	}

	public void setNomeOspite(String nomeOspite) {
		this.nomeOspite = nomeOspite;
	}

	public String getTelefonoOspite() {
		return telefonoOspite;
	}

	public void setTelefonoOspite(String telefonoOspite) {
		this.telefonoOspite = telefonoOspite;
	}

	public int getPostiLiberi() {
		return postiLiberi;
	}

	public void setPostiLiberi(int postiLiberi) {
		this.postiLiberi = postiLiberi;
	}
}