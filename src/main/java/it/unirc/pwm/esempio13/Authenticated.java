package it.unirc.pwm.esempio13;

import org.apache.struts2.action.Action;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.esempio13.utils.UserAware;

public class Authenticated extends ActionSupport implements UserAware, Action {

	private static final long serialVersionUID = 1L;
	private User user;
	
	public String execute(){
		return SUCCESS;
	}
	
	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user= user;
	}
}
