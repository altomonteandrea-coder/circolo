package it.unirc.pwm.circolo.action;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.PersonaDAO;
import it.unirc.pwm.circolo.dao.PersonaDAOHibernateImpl;
import it.unirc.pwm.circolo.model.Amministratore;
import it.unirc.pwm.circolo.model.Persona;

public class LoginAction extends ActionSupport {

	private String email;
	private String password;

	@Override
	public String execute() {
		PersonaDAO dao = new PersonaDAOHibernateImpl();
		Persona p = dao.getPersonaByEmail(email);

		if (p == null || !p.getPassword().equals(password)) {
			addActionError("Email o password errati");
			return INPUT;
		}

		if (p instanceof Amministratore) {
			ActionContext.getContext().getSession().put("admin", p);
			return "admin";
		}

		ActionContext.getContext().getSession().put("giocatore", p);
		return SUCCESS;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}