package it.unirc.pwm.circolo.action;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.PrenotazioneDAO;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOHibernateImpl;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.model.Prenotazione;

public class DisdiciAction extends ActionSupport {

	private int id; // arriva dal link: disdici.action?id=5

	@Override
	public String execute() {
		Giocatore giocatore = (Giocatore) ActionContext.getContext().getSession().get("giocatore");
		if (giocatore == null)
			return LOGIN;

		PrenotazioneDAO dao = new PrenotazioneDAOHibernateImpl();
		Prenotazione p = dao.getPrenotazione(id);

		// si può disdire solo una prenotazione che esiste, ha un organizzatore ed è
		// propria
		if (p != null && p.getOrganizzatore() != null && p.getOrganizzatore().getId() == giocatore.getId())
			dao.eliminaPrenotazione(p);

		return SUCCESS;
	}

	public void setId(int id) {
		this.id = id;
	}
}