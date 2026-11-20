package it.unirc.pwm.circolo.model;

public class CampoTennis extends Campo {

	private String superficie;
	private double supplementoLuci;

	public CampoTennis() {
	}

	public String getSuperficie() {
		return superficie;
	}

	public void setSuperficie(String superficie) {
		this.superficie = superficie;
	}

	public double getSupplementoLuci() {
		return supplementoLuci;
	}

	public void setSupplementoLuci(double supplementoLuci) {
		this.supplementoLuci = supplementoLuci;
	}

	@Override
	public String toString() {
		return "CampoTennis [id=" + getId() + ", nome=" + getNome() + ", attivo=" + isAttivo() + ", tariffa60="
				+ getTariffa60() + ", tariffa90=" + getTariffa90() + ", superficie=" + superficie + ", supplementoLuci="
				+ supplementoLuci + "]";
	}
}