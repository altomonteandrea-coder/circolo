package it.unirc.pwm.circolo.model;

public class Amministratore extends Persona {

	public Amministratore() {
	}

	@Override
	public String toString() {
		return "Amministratore [id=" + getId() + ", nome=" + getNome() + ", cognome=" + getCognome()
		+ ", email=" + getEmail() + "]";
	}

}
