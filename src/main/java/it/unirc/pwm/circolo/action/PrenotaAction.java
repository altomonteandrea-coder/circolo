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
import it.unirc.pwm.circolo.dao.PrenotazioneDAO;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOHibernateImpl;
import it.unirc.pwm.circolo.model.Campo;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.model.Prenotazione;

public class PrenotaAction extends ActionSupport {

	// valori che arrivano dal form
	private int idCampo;
	private String data;
	private String ora;
	private int durata;

	// valori che servono alle JSP
	private List<Campo> campi;
	private Prenotazione prenotazione;

	// 1. mostra il form
	public String form() {
		if (giocatoreLoggato() == null)
			return LOGIN;
		campi = new CampoDAOHibernateImpl().getCampi();
		return INPUT;
	}

	// 2. elabora il form
	@Override
	public String execute() {
		Giocatore giocatore = giocatoreLoggato();
		if (giocatore == null)
			return LOGIN;

		campi = new CampoDAOHibernateImpl().getCampi(); // serve se torniamo al form

		if (data == null || data.isEmpty()) {
			addActionError("Scegli una data");
			return INPUT;
		}

		CampoDAO campoDao = new CampoDAOHibernateImpl();
		PrenotazioneDAO prenotazioneDao = new PrenotazioneDAOHibernateImpl();

		Campo campo = campoDao.getCampo(idCampo);
		LocalDate giorno = LocalDate.parse(data);
		LocalTime inizio = LocalTime.parse(ora);

		// niente prenotazioni nel passato
		if (LocalDateTime.of(giorno, inizio).isBefore(LocalDateTime.now())) {
			addActionError("Non puoi prenotare nel passato");
			return INPUT;
		}
		// niente prenotazioni su un campo chiuso
		if (!campo.apertoIl(giorno)) {
			addActionError("Il campo è chiuso in quel giorno: " + campo.getMotivoChiusura());
			return INPUT;
		}

		// niente sovrapposizioni sullo stesso campo
		if (!prenotazioneDao.campoLibero(campo, giorno, inizio, durata)) {
			addActionError("Il campo è già occupato in quell'orario");
			return INPUT;
		}

		prenotazione = new Prenotazione();
		prenotazione.setCampo(campo);
		prenotazione.setOrganizzatore(giocatore);
		prenotazione.setData(giorno);
		prenotazione.setOraInizio(inizio);
		prenotazione.setDurata(durata);
		if (durata == 60)
			prenotazione.setPrezzo(campo.getTariffa60());
		else
			prenotazione.setPrezzo(campo.getTariffa90());

		prenotazioneDao.salvaPrenotazione(prenotazione);
		return SUCCESS;
	}

	// il giocatore messo in sessione dal login (null se non ha fatto il login)
	private Giocatore giocatoreLoggato() {
		return (Giocatore) ActionContext.getContext().getSession().get("giocatore");
	}

	// orari ogni 30 minuti, dalle 9:00 alle 21:00
	public List<String> getOrari() {
		List<String> orari = new ArrayList<>();
		for (LocalTime t = LocalTime.of(9, 0); !t.isAfter(LocalTime.of(21, 0)); t = t.plusMinutes(30))
			orari.add(t.toString());
		return orari;
	}

	public List<Campo> getCampi() {
		return campi;
	}

	public Prenotazione getPrenotazione() {
		return prenotazione;
	}

	public void setIdCampo(int idCampo) {
		this.idCampo = idCampo;
	}

	public void setData(String data) {
		this.data = data;
	}

	public void setOra(String ora) {
		this.ora = ora;
	}

	public void setDurata(int durata) {
		this.durata = durata;
	}

	public int getIdCampo() {
		return idCampo;
	}

	public String getData() {
		return data;
	}

	public String getOra() {
		return ora;
	}

	public int getDurata() {
		return durata;
	}
}