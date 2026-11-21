package it.unirc.pwm.circolo.action;

import java.util.List;

import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.CampoDAO;
import it.unirc.pwm.circolo.dao.CampoDAOHibernateImpl;
import it.unirc.pwm.circolo.model.Campo;

public class CampiAction extends ActionSupport {

	private List<Campo> campi;

	@Override
	public String execute() {
		CampoDAO dao = new CampoDAOHibernateImpl();
		campi = dao.getCampi();
		return SUCCESS;
	}

	public List<Campo> getCampi() {
		return campi;
	}
}