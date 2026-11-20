package it.unirc.pwm.circolo.model;

public abstract class Campo {

	private int id;
	private String nome;
	private boolean attivo;
	private double tariffa60;
	private double tariffa90;

	public double getTariffa60() {
		return tariffa60;
	}

	public void setTariffa60(double tariffa60) {
		this.tariffa60 = tariffa60;
	}

	public double getTariffa90() {
		return tariffa90;
	}

	public void setTariffa90(double tariffa90) {
		this.tariffa90 = tariffa90;
	}

	public Campo() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public boolean isAttivo() {
		return attivo;
	}

	public void setAttivo(boolean attivo) {
		this.attivo = attivo;
	}

	@Override
	public String toString() {
		return "Campo [id=" + id + ", nome=" + nome + ", attivo=" + attivo + ", tariffa60=" + tariffa60 + ", tariffa90="
				+ tariffa90 + "]";
	}

}