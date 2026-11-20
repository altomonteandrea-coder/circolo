package it.unirc.pwm.esempio13;

import java.util.Map;
import org.apache.struts2.action.SessionAware;

import org.apache.struts2.ActionSupport;


public class Login extends ActionSupport implements SessionAware {

	private static final long serialVersionUID = 1L;
	private String username;
	private String password;
	private Map<String,Object> session; 
	
	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String execute(){
		
		//DA FARE: ricerca dell'username nel database
		//DA FARE: confronto password
		
		// qualcosa tipo
		// User user = ricercaNelDB(getUsername(), getPassword());
		
		//dato che ancora non possiamo accedere al db, creiamo un oggetto nuovo
		User user = new User();
		if(getUsername()!=null){
			user.setUsername(getUsername());
			user.setPassword(getPassword());
		}
		
		if(Math.random()<.5){//il 50% delle volte simulo l'autenticazione fallita
			return INPUT;
		}
		else{
			session.put("user", user);
		}
		return SUCCESS;
	}

	public void withSession(Map<String, Object> session) {
		this.session = session;
	}
}
