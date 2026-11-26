package it.unirc.pwm.circolo.model;

import java.time.LocalDate;

// component: non ha una tabella sua, le sue colonne stanno nella tabella Campo
public class Chiusura {

	private String motivo; // es. "manutenzione ordinaria"
	private LocalDate dal; // vuoto = chiuso da subito
	private LocalDate fino; // vuoto = chiuso fino a nuovo avviso

	public Chiusura() {
	}

	// questo giorno è dentro il periodo di chiusura?
	public boolean comprende(LocalDate giorno) {
		if (dal != null && giorno.isBefore(dal))
			return false; // prima dell'inizio della chiusura
		if (fino != null && giorno.isAfter(fino))
			return false; // dopo la fine della chiusura
		return true;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public LocalDate getDal() {
		return dal;
	}

	public void setDal(LocalDate dal) {
		this.dal = dal;
	}

	public LocalDate getFino() {
		return fino;
	}

	public void setFino(LocalDate fino) {
		this.fino = fino;
	}
}