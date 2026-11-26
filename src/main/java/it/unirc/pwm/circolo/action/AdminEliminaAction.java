package it.unirc.pwm.circolo.action;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.PrenotazioneDAO;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOFactory;
import it.unirc.pwm.circolo.model.Prenotazione;

public class AdminEliminaAction extends ActionSupport {

	private int id;

	@Override
	public String execute() {
		if (ActionContext.getContext().getSession().get("admin") == null)
			return LOGIN;

		PrenotazioneDAO dao = PrenotazioneDAOFactory.getDAO();
		Prenotazione p = dao.getPrenotazione(id);
		if (p != null)
			dao.eliminaPrenotazione(p);
		return SUCCESS;
	}

	public void setId(int id) {
		this.id = id;
	}
}