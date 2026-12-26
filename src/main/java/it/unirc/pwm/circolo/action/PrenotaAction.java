package it.unirc.pwm.circolo.action;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.CampoDAOFactory;
import it.unirc.pwm.circolo.dao.GiocatoreDAOFactory;
import it.unirc.pwm.circolo.dao.PrenotazioneDAO;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOFactory;
import it.unirc.pwm.circolo.dao.SerieDAOFactory;
import it.unirc.pwm.circolo.model.Campo;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.model.Prenotazione;
import it.unirc.pwm.circolo.model.Serie;

public class PrenotaAction extends ActionSupport {

	// valori che arrivano dal form
	private int id; // prenotazione da modificare (0 = nuova)
	private int idCampo;
	private String data;
	private LocalTime ora; // convertita da OraConverter (vedi PrenotaAction-conversion.properties)
	private int durata;
	private int idGiocatore; // solo per l'admin (0 = ospite)
	private String nomeOspite;
	private String telefonoOspite;
	private int postiLiberi; // 0 = al completo, 1-3 = partita aperta (padel o tennis)
	private int settimane = 1; // 1 = solo questa volta, di più = serie settimanale

	// valori che servono alle JSP
	private List<Campo> campi;
	private List<Giocatore> giocatori;
	private Prenotazione prenotazione;
	private List<String> saltate = new ArrayList<>(); // date della serie non prenotate (gg/mm/aaaa)

	// 1. mostra il form
	public String form() {
		if (giocatoreLoggato() == null && !adminLoggato())
			return LOGIN;
		caricaMenu();

		if (id > 0) {
			Prenotazione p = PrenotazioneDAOFactory.getDAO().getPrenotazione(id);
			if (puoModificare(p)) { // admin, oppure prenotazione del giocatore ancora modificabile
				idCampo = p.getCampo().getId();
				data = p.getData().toString();
				ora = p.getOraInizio();
				durata = p.getDurata();
				if (p.getOrganizzatore() != null)
					idGiocatore = p.getOrganizzatore().getId();
				nomeOspite = p.getNomeOspite();
				telefonoOspite = p.getTelefonoOspite();
				postiLiberi = p.getPostiLiberi();
			} else {
				id = 0; // non è sua, o manca meno di 1 ora: si apre un form vuoto
			}
		}
		return INPUT;
	}

	// 2. elabora il form: una richiesta alla volta, così due persone non possono
	// prenotare lo stesso campo nello stesso istante
	@Override
	public String execute() {
		synchronized (PrenotaAction.class) {
			return prenota();
		}
	}

	// fa i controlli e salva la prenotazione
	private String prenota() {
		Giocatore giocatore = giocatoreLoggato();
		boolean admin = adminLoggato();
		if (giocatore == null && !admin)
			return LOGIN;

		caricaMenu();

		if (data == null || data.isEmpty()) {
			addActionError("Scegli una data");
			return INPUT;
		}

		// l'ora arriva già come LocalTime grazie al convertitore
		if (ora == null) {
			addActionError("Scegli un orario");
			return INPUT;
		}

		PrenotazioneDAO prenotazioneDao = PrenotazioneDAOFactory.getDAO();

		// si modifica solo se è permesso, altrimenti mi fermo con un errore
		Prenotazione esistente = null;
		if (id > 0) {
			esistente = prenotazioneDao.getPrenotazione(id);
			if (!puoModificare(esistente)) {
				addActionError("Non puoi più modificare questa prenotazione");
				return INPUT;
			}
		}

		Campo campo = CampoDAOFactory.getDAO().getCampo(idCampo);
		LocalDate giorno = LocalDate.parse(data);
		LocalTime inizio = ora;

		if (LocalDateTime.of(giorno, inizio).isBefore(LocalDateTime.now())) {
			addActionError("Non puoi prenotare nel passato");
			return INPUT;
		}

		// l'admin deve scegliere un giocatore oppure scrivere il nome dell'ospite
		if (admin && idGiocatore == 0 && (nomeOspite == null || nomeOspite.isEmpty())) {
			addActionError("Scegli un giocatore o scrivi il nome dell'ospite");
			return INPUT;
		}

		// prenotazione settimanale, solo per le prenotazioni nuove
		if (settimane > 1 && esistente == null)
			return prenotaSerie(campo, giorno, inizio, giocatore, admin, prenotazioneDao);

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

		compila(prenotazione, campo, giorno, inizio, giocatore, admin);

		// il DAO restituisce false se il salvataggio non riesce
		boolean salvata;
		if (modifica)
			salvata = prenotazioneDao.aggiornaPrenotazione(prenotazione);
		else
			salvata = prenotazioneDao.salvaPrenotazione(prenotazione);

		if (!salvata) {
			addActionError("Prenotazione non salvata, riprova");
			return INPUT;
		}
		return SUCCESS;
	}

	// crea una prenotazione per ogni settimana, saltando le date occupate o chiuse
	private String prenotaSerie(Campo campo, LocalDate primoGiorno, LocalTime inizio, Giocatore giocatore,
			boolean admin, PrenotazioneDAO prenotazioneDao) {
		Serie serie = new Serie();

		for (int i = 0; i < settimane; i++) {
			LocalDate giorno = primoGiorno.plusWeeks(i);

			if (!campo.apertoIl(giorno) || !prenotazioneDao.campoLibero(campo, giorno, inizio, durata)) {
				// questa settimana no: me la segno in formato italiano, serve solo da mostrare
				saltate.add(giorno.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
				continue;
			}

			Prenotazione p = new Prenotazione();
			compila(p, campo, giorno, inizio, giocatore, admin);
			p.setPostiLiberi(0); // una serie nasce sempre al completo
			serie.aggiungi(p);

			if (prenotazione == null)
				prenotazione = p; // la prima, da mostrare nella pagina di conferma
		}

		if (serie.getPrenotazioni().isEmpty()) {
			addActionError("Nessuna settimana disponibile: il campo è occupato o chiuso in tutte le date");
			return INPUT;
		}

		// il cascade salva tutte le prenotazioni
		if (!SerieDAOFactory.getDAO().salvaSerie(serie)) {
			addActionError("Prenotazioni non salvate, riprova");
			return INPUT;
		}
		return SUCCESS;
	}

	// riempie una prenotazione con i dati del form (usato da execute e da
	// prenotaSerie)
	private void compila(Prenotazione p, Campo campo, LocalDate giorno, LocalTime inizio, Giocatore giocatore,
			boolean admin) {
		// a chi è intestata
		if (admin) {
			if (idGiocatore > 0) {
				p.setOrganizzatore(GiocatoreDAOFactory.getDAO().getGiocatore(idGiocatore));
				p.setNomeOspite(null);
				p.setTelefonoOspite(null);
			} else {
				p.setOrganizzatore(null);
				p.setNomeOspite(nomeOspite);
				p.setTelefonoOspite(telefonoOspite);
			}
		} else {
			p.setOrganizzatore(giocatore);
		}

		p.setCampo(campo);
		p.setData(giorno);
		p.setOraInizio(inizio);
		p.setDurata(durata);
		if (durata == 60)
			p.setPrezzo(campo.getTariffa60());
		else
			p.setPrezzo(campo.getTariffa90());

		// partita aperta: quanti giocatori mancano (0 = al completo), padel o tennis
		p.setPostiLiberi(postiLiberi);
	}

	// chi può modificare questa prenotazione?
	private boolean puoModificare(Prenotazione p) {
		if (p == null)
			return false;
		if (adminLoggato())
			return true; // il gestore sempre
		Giocatore g = giocatoreLoggato();
		return g != null && p.getOrganizzatore() != null && p.getOrganizzatore().getId() == g.getId()
				&& p.disdicibile(); // a meno di 1 ora dall'inizio il giocatore non può più cambiarla
	}

	private void caricaMenu() {
		campi = CampoDAOFactory.getDAO().getCampi();
		if (adminLoggato())
			giocatori = GiocatoreDAOFactory.getDAO().getGiocatori();
	}

	private Giocatore giocatoreLoggato() {
		return (Giocatore) ActionContext.getContext().getSession().get("giocatore");
	}

	private boolean adminLoggato() {
		return ActionContext.getContext().getSession().get("admin") != null;
	}

	// per la nota nelle JSP: fino a quante ore prima si può disdire
	public int getOrePreavviso() {
		return Prenotazione.ORE_PREAVVISO;
	}

	// per la JSP: la serie ha saltato qualche settimana?
	public boolean isCiSonoDateSaltate() {
		return !saltate.isEmpty();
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

	public List<String> getSaltate() {
		return saltate;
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

	public LocalTime getOra() {
		return ora;
	}

	public void setOra(LocalTime ora) {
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

	public int getSettimane() {
		return settimane;
	}

	public void setSettimane(int settimane) {
		this.settimane = settimane;
	}
}