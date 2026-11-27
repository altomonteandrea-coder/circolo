package it.unirc.pwm.circolo.action;

import java.util.List;

import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.CampoDAOFactory;
import it.unirc.pwm.circolo.model.Campo;

public class CampiAction extends ActionSupport {

	private List<Campo> campi;

	@Override
	public String execute() {
		campi = CampoDAOFactory.getDAO().getCampi();
		return SUCCESS;
	}

	public List<Campo> getCampi() {
		return campi;
	}
}