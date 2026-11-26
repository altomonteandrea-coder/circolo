package it.unirc.pwm.circolo.action;

import java.util.List;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.PrenotazioneDAOFactory;
import it.unirc.pwm.circolo.model.Prenotazione;

public class AdminPrenotazioniAction extends ActionSupport {

	private List<Prenotazione> prenotazioni;

	@Override
	public String execute() {
		if (ActionContext.getContext().getSession().get("admin") == null)
			return LOGIN;

		prenotazioni = PrenotazioneDAOFactory.getDAO().getPrenotazioni();
		return SUCCESS;
	}

	public List<Prenotazione> getPrenotazioni() {
		return prenotazioni;
	}
}