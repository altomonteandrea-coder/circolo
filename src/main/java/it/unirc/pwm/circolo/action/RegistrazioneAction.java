package it.unirc.pwm.circolo.action;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.GiocatoreDAO;
import it.unirc.pwm.circolo.dao.GiocatoreDAOHibernateImpl;
import it.unirc.pwm.circolo.model.Giocatore;

public class RegistrazioneAction extends ActionSupport {

	// valori che arrivano dal form
	private String nome;
	private String cognome;
	private String email;
	private String password;
	private String telefono;

	@Override
	public String execute() {
		// 1. campi obbligatori
		if (vuoto(nome) || vuoto(cognome) || vuoto(email) || vuoto(password)) {
			addActionError("Nome, cognome, email e password sono obbligatori");
			return INPUT;
		}

		// 2. email già registrata
		GiocatoreDAO dao = new GiocatoreDAOHibernateImpl();
		if (dao.getGiocatoreByEmail(email) != null) {
			addActionError("Esiste già un giocatore con questa email");
			return INPUT;
		}

		// 3. creo e salvo il giocatore
		Giocatore g = new Giocatore();
		g.setNome(nome);
		g.setCognome(cognome);
		g.setEmail(email);
		g.setPassword(password);
		g.setTelefono(telefono);
		g.setAttivo(true);
		dao.salvaGiocatore(g);

		// 4. lo considero già entrato
		ActionContext.getContext().getSession().put("giocatore", g);
		return SUCCESS;
	}

	private boolean vuoto(String s) {
		return s == null || s.isEmpty();
	}

	// getter e setter: i setter li usa il form, i getter servono a ricompilarlo
	// dopo un errore
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		this.cognome = cognome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
}