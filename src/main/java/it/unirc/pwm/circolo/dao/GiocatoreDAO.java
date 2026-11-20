package it.unirc.pwm.circolo.dao;

import java.util.List;

import it.unirc.pwm.circolo.model.Giocatore;

public interface GiocatoreDAO {


	    public boolean salvaGiocatore(Giocatore g);     // Create: salva un campo nuovo
	    public Giocatore getGiocatore(int id);          // Read: cerca un campo per id
	    public List<Giocatore> getGiocatori();          // Read: tutti i campi
	    public boolean eliminaGiocatore(Giocatore g);   // Delete: cancella un campo
		public boolean aggiornaGiocatore(Giocatore modificato);
		public Giocatore getGiocatoreByEmail(String email);
	}