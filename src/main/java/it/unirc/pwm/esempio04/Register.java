package it.unirc.pwm.esempio04;

import org.apache.struts2.ActionSupport;

public class Register extends ActionSupport {

	private static final long serialVersionUID = 1L;
	private String name;
	private String username;
	private String password;

	public String execute(){
		User user = new User();
		user.setName(getName());
		user.setUsername(getUsername());
		user.setPassword(getPassword());
				
		return SUCCESS;
	}
	
	
	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
	public void validate(){
		if( getPassword().length()==0){
			this.addFieldError("password", "Password is required.");
		}
		
		if(getPassword().length()<6){
			this.addFieldError("password", "Password must be longer than 6 chars.");
		}
		
		if( getName().length()==0){
			this.addFieldError("name", "Real name is required.");
		}
		
		if( getUsername().length()==0){
			this.addFieldError("username", "Username is required.");
		}	
	}
}
