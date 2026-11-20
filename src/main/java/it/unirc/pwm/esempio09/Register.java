package it.unirc.pwm.esempio09;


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
		if( getUser().getPassword().length()==0){
			this.addFieldError("user.password", this.getText("password.required"));
		}

		if(getUser().getPassword().length()<6){
			this.addActionError(getText("password.short"));
		}

		if( getUser().getName().length()==0){
			this.addFieldError("user.name", getText("name.required"));
		}

		if( getUser().getUsername().length()==0){
			this.addFieldError("user.username", getText("username.required"));
		}
	}
}
