package it.unirc.pwm.circolo.model;

import java.util.HashSet;
import java.util.Set;

public class Serie {

	private int id;
	private Set<Prenotazione> prenotazioni = new HashSet<>();

	public Serie() {
	}

	// aggiunge una prenotazione alla serie e collega anche la prenotazione alla
	// serie
	public void aggiungi(Prenotazione p) {
		prenotazioni.add(p);
		p.setSerie(this);
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Set<Prenotazione> getPrenotazioni() {
		return prenotazioni;
	}

	public void setPrenotazioni(Set<Prenotazione> prenotazioni) {
		this.prenotazioni = prenotazioni;
	}
}