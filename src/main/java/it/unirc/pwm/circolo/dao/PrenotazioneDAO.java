package it.unirc.pwm.circolo.dao;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import it.unirc.pwm.circolo.model.Campo;
import it.unirc.pwm.circolo.model.Prenotazione;

public interface PrenotazioneDAO {
	public boolean salvaPrenotazione(Prenotazione p);

	public boolean campoLibero(Campo campo, LocalDate data, LocalTime inizio, int durata);

	public Prenotazione getPrenotazione(int id);

	public List<Prenotazione> getPrenotazioni();

	public boolean eliminaPrenotazione(Prenotazione p);

	public boolean aggiornaPrenotazione(Prenotazione p);
}