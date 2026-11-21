package it.unirc.pwm.circolo.action;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.GiocatoreDAO;
import it.unirc.pwm.circolo.dao.GiocatoreDAOHibernateImpl;
import it.unirc.pwm.circolo.model.Giocatore;

public class LoginAction extends ActionSupport {

	private String email;
	private String password;

	@Override
	public String execute() {
		GiocatoreDAO dao = new GiocatoreDAOHibernateImpl();
		Giocatore g = dao.getGiocatoreByEmail(email);

		if (g == null || !g.getPassword().equals(password)) {
			addActionError("Email o password errati");
			return INPUT;
		}

		ActionContext.getContext().getSession().put("giocatore", g);
		return SUCCESS;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}