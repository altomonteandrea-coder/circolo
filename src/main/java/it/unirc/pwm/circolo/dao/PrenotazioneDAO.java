package it.unirc.pwm.circolo.dao;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import it.unirc.pwm.circolo.model.Campo;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.model.Prenotazione;

public interface PrenotazioneDAO {
	public boolean salvaPrenotazione(Prenotazione p);

	public Prenotazione getPrenotazione(int id);

	public List<Prenotazione> getPrenotazioni();

	public List<Prenotazione> getPrenotazioniDi(Giocatore g);

	public List<Prenotazione> getPartiteAperte();

	public boolean eliminaPrenotazione(Prenotazione p);

	public boolean aggiornaPrenotazione(Prenotazione p);

	public boolean campoLibero(Campo campo, LocalDate data, LocalTime inizio, int durata);

	public boolean campoLibero(Campo campo, LocalDate data, LocalTime inizio, int durata, int idDaIgnorare);
}