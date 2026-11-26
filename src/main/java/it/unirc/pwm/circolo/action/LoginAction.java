package it.unirc.pwm.circolo.action;

import java.util.Map;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.PersonaDAO;
import it.unirc.pwm.circolo.dao.PersonaDAOFactory;
import it.unirc.pwm.circolo.model.Amministratore;
import it.unirc.pwm.circolo.model.Persona;

public class LoginAction extends ActionSupport {

	private String email;
	private String password;

	@Override
	public String execute() {
		PersonaDAO dao = PersonaDAOFactory.getDAO();
		Persona p = dao.getPersonaByEmail(email);

		if (p == null || !p.getPassword().equals(password)) {
			addActionError("Email o password errati");
			return INPUT;
		}

		Map<String, Object> sessione = ActionContext.getContext().getSession();
		if (p instanceof Amministratore) {
			sessione.put("admin", p);
			return "admin";
		}

		sessione.put("giocatore", p);
		return SUCCESS;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}