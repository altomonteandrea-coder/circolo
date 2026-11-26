package it.unirc.pwm.circolo.json;

import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.PersonaDAO;
import it.unirc.pwm.circolo.dao.PersonaDAOFactory;
import it.unirc.pwm.circolo.model.Amministratore;
import it.unirc.pwm.circolo.model.Persona;

public class LoginJsonAction extends ActionSupport {

	// arrivano dall'app (servono solo i setter)
	private String email;
	private String password;

	// vanno nel JSON (servono solo i getter)
	private boolean ok = false;
	private int id;
	private String nome;

	@Override
	public String execute() {
		PersonaDAO dao = PersonaDAOFactory.getDAO();
		Persona p = dao.getPersonaByEmail(email);

		if (p != null && p.getPassword().equals(password) && !(p instanceof Amministratore)) {
			ok = true;
			id = p.getId();
			nome = p.getNome();
		}
		return SUCCESS;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public boolean isOk() {
		return ok;
	}

	public int getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}
}