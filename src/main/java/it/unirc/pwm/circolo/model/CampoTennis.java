package it.unirc.pwm.circolo.model;

public class CampoTennis extends Campo {

	private String superficie; // terra rossa, erba, cemento...

	public CampoTennis() {
	}

	public String getSuperficie() {
		return superficie;
	}

	public void setSuperficie(String superficie) {
		this.superficie = superficie;
	}

	@Override
	public String toString() {
		return "CampoTennis [id=" + getId() + ", nome=" + getNome() + ", attivo=" + isAttivo() + ", tariffa60="
				+ getTariffa60() + ", tariffa90=" + getTariffa90() + ", superficie=" + superficie + "]";
	}
}