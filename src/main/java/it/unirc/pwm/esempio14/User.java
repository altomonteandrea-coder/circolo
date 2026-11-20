package it.unirc.pwm.esempio14;

import java.util.Date;

public class User {
	String name;
	String username;
	String password;
	Date dataDiNascita;
	String email;
	char sesso;
	Boolean accettaCondizioni;

	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	public Date getDataDiNascita() {
		return dataDiNascita;
	}
	public void setDataDiNascita(Date dataDiNascita) {
		this.dataDiNascita = dataDiNascita;
	}

	public char getSesso() {
		return sesso;
	}
	public void setSesso(char sesso) {
		this.sesso = sesso;
	}
	public Boolean getAccettaCondizioni() {
		return accettaCondizioni;
	}
	public void setAccettaCondizioni(Boolean accettaCondizioni) {
		this.accettaCondizioni = accettaCondizioni;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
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
}
