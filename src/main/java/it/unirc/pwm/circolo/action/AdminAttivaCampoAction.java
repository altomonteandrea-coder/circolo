package it.unirc.pwm.circolo.action;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.CampoDAO;
import it.unirc.pwm.circolo.dao.CampoDAOHibernateImpl;
import it.unirc.pwm.circolo.model.Campo;

public class AdminAttivaCampoAction extends ActionSupport {

	private int id;

	@Override
	public String execute() {
		if (ActionContext.getContext().getSession().get("admin") == null)
			return LOGIN;

		CampoDAO dao = new CampoDAOHibernateImpl();
		Campo c = dao.getCampo(id);
		if (c != null) {
			c.setAttivo(true);
			c.setMotivoChiusura(null);
			c.setChiusoFino(null);
			dao.aggiornaCampo(c);
		}
		return SUCCESS;
	}

	public void setId(int id) {
		this.id = id;
	}
}