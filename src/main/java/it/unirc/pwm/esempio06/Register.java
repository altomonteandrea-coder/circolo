package it.unirc.pwm.esempio06;

import org.apache.struts2.ActionSupport;

public class Register extends ActionSupport{

	private static final long serialVersionUID = 1L;
	private User user;
	public User getUser(){
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}

	public String execute(){
		
		addActionMessage("Registrazione OK");
		
		return SUCCESS;
	}
	
	public void validate(){
		if( user.getPassword().length()==0){
			this.addFieldError("password", "Password is required.");
		}
		
		if(user.getPassword().length()<6){
			this.addFieldError("password", "Password must be longer than 6 chars.");
		}
		
		if( user.getName().length()==0){
			this.addFieldError("name", "Real name is required.");
		}
		
		if( user.getUsername().length()==0){
			this.addFieldError("username", "Username is required.");
		}	
		
		if(user.getPassword().equals(user.getUsername())){
			this.addActionError(getText("Password should be different from username"));
		}
		
	}
}
