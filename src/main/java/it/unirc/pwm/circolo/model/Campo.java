package it.unirc.pwm.circolo.model;

import java.time.LocalDate;

public abstract class Campo {

	private int id;
	private String nome;
	private boolean attivo;
	private double tariffa60;
	private double tariffa90;
	private Chiusura chiusura; // component: motivo, dal, fino (vuota se il campo non è mai stato chiuso)

	public Campo() {
	}

	// il campo è aperto in questo giorno?
	public boolean apertoIl(LocalDate giorno) {
		if (attivo)
			return true;
		if (chiusura == null)
			return false; // chiuso, senza date: chiuso sempre
		return !chiusura.comprende(giorno); // aperto se il giorno è fuori dal periodo di chiusura
	}

	// metodi di comodità per le JSP e le action che leggono la chiusura:
	// così le pagine possono continuare a scrivere campo.motivoChiusura
	public String getMotivoChiusura() {
		return chiusura == null ? null : chiusura.getMotivo();
	}

	public LocalDate getChiusoDal() {
		return chiusura == null ? null : chiusura.getDal();
	}

	public LocalDate getChiusoFino() {
		return chiusura == null ? null : chiusura.getFino();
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

	public Chiusura getChiusura() {
		return chiusura;
	}

	public void setChiusura(Chiusura chiusura) {
		this.chiusura = chiusura;
	}

	@Override
	public String toString() {
		return "Campo [id=" + id + ", nome=" + nome + ", attivo=" + attivo + ", tariffa60=" + tariffa60 + ", tariffa90="
				+ tariffa90 + "]";
	}
}