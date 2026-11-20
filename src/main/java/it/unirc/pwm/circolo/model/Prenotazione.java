package it.unirc.pwm.circolo.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Prenotazione {

	private int id;
	private LocalDate data;
	private LocalTime oraInizio;
	private int durata; // 60 o 90 minuti
	private double prezzo; // il prezzo al momento della prenotazione
	private Campo campo; // il campo prenotato (padel o tennis)
	private Giocatore organizzatore;

	public Prenotazione() {
	}

	@Override
	public String toString() {
		return "Prenotazione [id=" + id + ", data=" + data + ", oraInizio=" + oraInizio + ", durata=" + durata
				+ ", prezzo=" + prezzo + ", campo=" + campo.getNome() + ", organizzatore=" + organizzatore.getEmail()
				+ "]";
	}
}