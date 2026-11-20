package it.unirc.pwm.esempio02;

import org.apache.struts2.ActionSupport;

public class Register extends ActionSupport {

	private static final long serialVersionUID = 1L;
	private User user;
		
	public String execute(){
		//l'oggetto user � inizializzato da struts
		return SUCCESS;
	}
	
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
}
