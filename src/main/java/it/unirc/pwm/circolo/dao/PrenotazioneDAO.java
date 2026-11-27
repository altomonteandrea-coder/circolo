package it.unirc.pwm.circolo.dao;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import it.unirc.pwm.circolo.model.Campo;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.model.Prenotazione;

public interface PrenotazioneDAO {

	boolean salvaPrenotazione(Prenotazione p);

	Prenotazione getPrenotazione(int id);

	List<Prenotazione> getPrenotazioni();

	List<Prenotazione> cercaPrenotazioni(String testo, int idCampo, boolean soloFuture, LocalDate giorno);

	List<Prenotazione> getPrenotazioniDi(Giocatore g);

	List<Prenotazione> getPartecipazioniDi(Giocatore g);

	Prenotazione getProssimaPartita(Giocatore g);

	List<Prenotazione> getPartiteAperte();

	boolean eliminaPrenotazione(Prenotazione p);

	boolean aggiornaPrenotazione(Prenotazione p);

	boolean campoLibero(Campo campo, LocalDate data, LocalTime inizio, int durata);

	boolean campoLibero(Campo campo, LocalDate data, LocalTime inizio, int durata, int idDaIgnorare);

	Object[] getTotali();

	List<Object[]> getStatistichePerCampo();

	List<Object[]> getOrePiuRichieste();

	List<Object[]> getGiocatoriPiuAttivi();

}