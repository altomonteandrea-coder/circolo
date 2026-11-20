package it.unirc.pwm.circolo.model;

public class CampoPadel extends Campo {

	public CampoPadel() {
	}

	@Override
	public String toString() {
		return "CampoPadel [id=" + getId() + ", nome=" + getNome() + ", attivo=" + isAttivo()
				+ ", tariffa60=" + getTariffa60() + ", tariffa90=" + getTariffa90() + "]";
	}
}