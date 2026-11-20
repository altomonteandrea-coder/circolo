package it.unirc.pwm.esempio05;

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
		return SUCCESS;
	}

}
