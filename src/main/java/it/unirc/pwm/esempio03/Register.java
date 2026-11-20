package it.unirc.pwm.esempio03;

import org.apache.struts2.ActionSupport;
import org.apache.struts2.ModelDriven;

public class Register extends ActionSupport implements ModelDriven<User> {

	private static final long serialVersionUID = 1L;
	private User user;
	
	public Register() {
		user=new User();
	}
	
	public void setUser(User user) {
		this.user = user;
	}

	public User getUser(){
		return user;
	}

	public String execute(){
		return "success";
	}

	@Override
	public User getModel() {
		return user;
	}
}
