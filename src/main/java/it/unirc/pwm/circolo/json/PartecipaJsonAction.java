package it.unirc.pwm.circolo.json;

import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.GiocatoreDAOFactory;
import it.unirc.pwm.circolo.dao.PrenotazioneDAO;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOFactory;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.model.Prenotazione;

public class PartecipaJsonAction extends ActionSupport {

	// arrivano dall'app
	private int id; // la partita
	private int idGiocatore; // chi partecipa (salvato nell'app al login)

	// vanno nel JSON
	private boolean ok = false;
	private String messaggio;

	@Override
	public String execute() {
		PrenotazioneDAO dao = PrenotazioneDAOFactory.getDAO();
		Prenotazione p = dao.getPrenotazione(id);
		Giocatore giocatore = GiocatoreDAOFactory.getDAO().getGiocatore(idGiocatore);

		if (p == null || giocatore == null) {
			messaggio = "Partita o giocatore non trovati";
			return SUCCESS;
		}
		if (p.getPostiLiberi() <= 0) {
			messaggio = "Non ci sono più posti liberi";
			return SUCCESS;
		}
		if (p.getOrganizzatore() != null && p.getOrganizzatore().getId() == giocatore.getId()) {
			messaggio = "Sei l'organizzatore di questa partita";
			return SUCCESS;
		}
		for (Giocatore g : p.getPartecipanti()) {
			if (g.getId() == giocatore.getId()) {
				messaggio = "Sei già iscritto";
				return SUCCESS;
			}
		}

		p.getPartecipanti().add(giocatore);
		p.setPostiLiberi(p.getPostiLiberi() - 1);
		dao.aggiornaPrenotazione(p);
		ok = true;
		messaggio = "Iscrizione fatta!";
		return SUCCESS;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setIdGiocatore(int idGiocatore) {
		this.idGiocatore = idGiocatore;
	}

	public boolean isOk() {
		return ok;
	}

	public String getMessaggio() {
		return messaggio;
	}
}