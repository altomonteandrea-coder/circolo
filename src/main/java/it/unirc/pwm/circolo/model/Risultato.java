package it.unirc.pwm.circolo.model;

import java.time.LocalDate;

// one-to-one con Prenotazione: ha lo stesso id della prenotazione a cui appartiene
public class Risultato {

	private int id; // uguale all'id della prenotazione
	private String punteggio; // es. "6-4 3-6 7-5"
	private LocalDate dataInserimento;
	private Prenotazione prenotazione; // la partita a cui si riferisce

	public Risultato() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getPunteggio() {
		return punteggio;
	}

	public void setPunteggio(String punteggio) {
		this.punteggio = punteggio;
	}

	public LocalDate getDataInserimento() {
		return dataInserimento;
	}

	public void setDataInserimento(LocalDate dataInserimento) {
		this.dataInserimento = dataInserimento;
	}

	public Prenotazione getPrenotazione() {
		return prenotazione;
	}

	public void setPrenotazione(Prenotazione prenotazione) {
		this.prenotazione = prenotazione;
	}
}