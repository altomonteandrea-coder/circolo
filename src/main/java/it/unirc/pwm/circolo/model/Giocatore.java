package it.unirc.pwm.circolo.model;

public class Giocatore extends Persona {

	private String telefono;
	private boolean attivo;

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public boolean isAttivo() {
		return attivo;
	}

	public void setAttivo(boolean attivo) {
		this.attivo = attivo;
	}

	@Override
	public String toString() {
		return "Giocatore [id=" + getId() + ", nome=" + getNome() + ", cognome=" + getCognome() + ", email="
				+ getEmail() + ", telefono=" + telefono + ", attivo=" + attivo + "]";
	}

	public Giocatore() {

	}
}
