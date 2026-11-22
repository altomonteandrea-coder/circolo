package it.unirc.pwm.circolo.action;

import java.util.List;

import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.PrenotazioneDAO;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOHibernateImpl;
import it.unirc.pwm.circolo.model.Prenotazione;

public class PartiteAperteAction extends ActionSupport {

	private List<Prenotazione> partite;

	@Override
	public String execute() {
		PrenotazioneDAO dao = new PrenotazioneDAOHibernateImpl();
		partite = dao.getPartiteAperte();
		return SUCCESS;
	}

	public List<Prenotazione> getPartite() {
		return partite;
	}
}