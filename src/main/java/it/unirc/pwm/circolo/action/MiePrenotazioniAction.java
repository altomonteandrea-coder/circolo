package it.unirc.pwm.circolo.action;

import java.util.List;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.PrenotazioneDAOHibernateImpl;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.model.Prenotazione;

public class MiePrenotazioniAction extends ActionSupport {

	private List<Prenotazione> prenotazioni;

	@Override
	public String execute() {
		Giocatore giocatore = (Giocatore) ActionContext.getContext().getSession().get("giocatore");
		if (giocatore == null)
			return LOGIN;

		prenotazioni = new PrenotazioneDAOHibernateImpl().getPrenotazioniDi(giocatore);
		return SUCCESS;
	}

	public List<Prenotazione> getPrenotazioni() {
		return prenotazioni;
	}
}