package it.unirc.pwm.circolo.action;

import java.util.List;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.CampoDAOHibernateImpl;
import it.unirc.pwm.circolo.model.Campo;

public class AdminCampiAction extends ActionSupport {

	private List<Campo> campi;

	@Override
	public String execute() {
		if (ActionContext.getContext().getSession().get("admin") == null)
			return LOGIN;

		campi = new CampoDAOHibernateImpl().getCampi();
		return SUCCESS;
	}

	public List<Campo> getCampi() {
		return campi;
	}
}