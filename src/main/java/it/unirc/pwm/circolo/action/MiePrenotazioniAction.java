package it.unirc.pwm.circolo.action;

import java.util.List;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.PrenotazioneDAO;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOFactory;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.model.Prenotazione;

public class MiePrenotazioniAction extends ActionSupport {

	private List<Prenotazione> prenotazioni; // quelle che organizzo io
	private List<Prenotazione> partecipazioni; // le partite aperte a cui mi sono unito

	@Override
	public String execute() {
		Giocatore giocatore = (Giocatore) ActionContext.getContext().getSession().get("giocatore");
		if (giocatore == null)
			return LOGIN;

		PrenotazioneDAO dao = PrenotazioneDAOFactory.getDAO();
		prenotazioni = dao.getPrenotazioniDi(giocatore);
		partecipazioni = dao.getPartecipazioniDi(giocatore);
		return SUCCESS;
	}

	public List<Prenotazione> getPrenotazioni() {
		return prenotazioni;
	}

	public List<Prenotazione> getPartecipazioni() {
		return partecipazioni;
	}
}