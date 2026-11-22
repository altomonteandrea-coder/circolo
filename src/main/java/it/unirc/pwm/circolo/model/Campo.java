package it.unirc.pwm.circolo.model;

import java.time.LocalDate;

public abstract class Campo {

	private int id;
	private String nome;
	private boolean attivo;
	private double tariffa60;
	private double tariffa90;
	private String motivoChiusura; // es. "manutenzione ordinaria"
	private LocalDate chiusoDal; // facoltativa: prima di questa data il campo è ancora aperto
	private LocalDate chiusoFino; // facoltativa: dopo questa data il campo si riapre da solo

	public Campo() {
	}

	// il campo è aperto in questo giorno?
	public boolean apertoIl(LocalDate giorno) {
		if (attivo)
			return true;
		if (chiusoDal != null && giorno.isBefore(chiusoDal))
			return true; // la chiusura non è ancora cominciata
		if (chiusoFino != null && giorno.isAfter(chiusoFino))
			return true; // la chiusura è già finita
		return false; // il giorno è dentro il periodo di chiusura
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

	public String getMotivoChiusura() {
		return motivoChiusura;
	}

	public void setMotivoChiusura(String motivoChiusura) {
		this.motivoChiusura = motivoChiusura;
	}

	public LocalDate getChiusoDal() {
		return chiusoDal;
	}

	public void setChiusoDal(LocalDate chiusoDal) {
		this.chiusoDal = chiusoDal;
	}

	public LocalDate getChiusoFino() {
		return chiusoFino;
	}

	public void setChiusoFino(LocalDate chiusoFino) {
		this.chiusoFino = chiusoFino;
	}

	@Override
	public String toString() {
		return "Campo [id=" + id + ", nome=" + nome + ", attivo=" + attivo + ", tariffa60=" + tariffa60 + ", tariffa90="
				+ tariffa90 + "]";
	}
}