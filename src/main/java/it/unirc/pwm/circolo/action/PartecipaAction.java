package it.unirc.pwm.circolo.action;

import java.util.Map;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.GiocatoreDAOFactory;
import it.unirc.pwm.circolo.dao.PrenotazioneDAO;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOFactory;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.model.Prenotazione;

public class PartecipaAction extends ActionSupport {

	private int id; // la prenotazione a cui partecipare
	private int idGiocatore; // dal gestore o dall'organizzatore: 0 = ospite, altrimenti un registrato
	private String nomeOspite; // dal gestore o dall'organizzatore, se aggiunge un ospite

	private Map<String, Object> sessione;

	@Override
	public String execute() {
		sessione = ActionContext.getContext().getSession();
		boolean admin = sessione.get("admin") != null;
		Giocatore loggato = (Giocatore) sessione.get("giocatore");
		if (!admin && loggato == null)
			return LOGIN;

		// carico la prenotazione: deve esistere, avere posti liberi e non essere già
		// iniziata
		PrenotazioneDAO dao = PrenotazioneDAOFactory.getDAO();
		Prenotazione p = dao.getPrenotazione(id);
		if (p == null)
			return esito("Partita non trovata");
		if (p.getPostiLiberi() <= 0)
			return esito("Non ci sono più posti liberi in questa partita");
		if (p.giaIniziata())
			return esito("La partita è già iniziata");

		// chi può aggiungere altre persone? il gestore, oppure l'organizzatore di
		// questa partita
		boolean organizzatore = loggato != null && p.getOrganizzatore() != null
				&& p.getOrganizzatore().getId() == loggato.getId();
		boolean puoAggiungereAltri = admin || organizzatore;

		// caso 1: aggiunge un ospite non registrato, basta il nome
		if (puoAggiungereAltri && idGiocatore == 0) {
			if (nomeOspite == null || nomeOspite.isEmpty())
				return esito("Scrivi il nome dell'ospite");
			if (p.getOspitiPartita() == null)
				p.setOspitiPartita(nomeOspite);
			else
				p.setOspitiPartita(p.getOspitiPartita() + ", " + nomeOspite);
			p.setPostiLiberi(p.getPostiLiberi() - 1);
			dao.aggiornaPrenotazione(p);
			return esito("Ospite aggiunto: " + nomeOspite);
		}

		// caso 2: un giocatore registrato, scelto dal menù oppure quello loggato
		Giocatore giocatore;
		if (puoAggiungereAltri)
			giocatore = GiocatoreDAOFactory.getDAO().getGiocatore(idGiocatore);
		else
			giocatore = loggato;
		if (giocatore == null)
			return esito("Giocatore non trovato");

		if (p.getOrganizzatore() != null && p.getOrganizzatore().getId() == giocatore.getId())
			return esito("L'organizzatore fa già parte della partita");
		for (Giocatore g : p.getPartecipanti()) {
			if (g.getId() == giocatore.getId())
				return esito(giocatore.getNome() + " è già iscritto a questa partita");
		}

		p.getPartecipanti().add(giocatore);
		p.setPostiLiberi(p.getPostiLiberi() - 1);
		dao.aggiornaPrenotazione(p);
		return esito("Iscrizione fatta: " + giocatore.getNome() + " partecipa alla partita");
	}

	// lascio un messaggio in sessione: la pagina delle partite aperte lo mostra una
	// volta
	private String esito(String testo) {
		sessione.put("avviso", testo);
		return SUCCESS;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setIdGiocatore(int idGiocatore) {
		this.idGiocatore = idGiocatore;
	}

	public void setNomeOspite(String nomeOspite) {
		this.nomeOspite = nomeOspite;
	}
}