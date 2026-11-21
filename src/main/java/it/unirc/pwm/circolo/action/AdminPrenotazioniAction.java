package it.unirc.pwm.circolo.action;

import java.util.List;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.PrenotazioneDAOHibernateImpl;
import it.unirc.pwm.circolo.model.Prenotazione;

public class AdminPrenotazioniAction extends ActionSupport {

	private List<Prenotazione> prenotazioni;

	@Override
	public String execute() {
		if (ActionContext.getContext().getSession().get("admin") == null)
			return LOGIN;

		prenotazioni = new PrenotazioneDAOHibernateImpl().getPrenotazioni();
		return SUCCESS;
	}

	public List<Prenotazione> getPrenotazioni() {
		return prenotazioni;
	}
}