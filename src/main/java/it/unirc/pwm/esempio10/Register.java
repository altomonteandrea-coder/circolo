package it.unirc.pwm.esempio10;

import org.apache.struts2.ActionSupport;


public class Register extends ActionSupport{

	private static final long serialVersionUID = 1L;
	private User user;
	
	public User getUser(){
		return user;
	}public void setUser(User user) {
		this.user = user;
	}

	public String execute() throws Exception{
		
		addActionMessage("Registrazione OK");
		
		return SUCCESS;
	}

}
