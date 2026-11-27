package it.unirc.pwm.circolo.action;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

public class LogoutAction extends ActionSupport {

	@Override
	public String execute() {
		ActionContext.getContext().getSession().remove("giocatore");
		ActionContext.getContext().getSession().remove("admin");
		return SUCCESS;
	}
}