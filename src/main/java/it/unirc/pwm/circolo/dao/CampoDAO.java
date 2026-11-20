package it.unirc.pwm.circolo.dao;

import java.util.List;

import it.unirc.pwm.circolo.model.Campo;


	public interface CampoDAO {
	    public boolean salvaCampo(Campo c);     // Create: salva un campo nuovo
	    public Campo getCampo(int id);          // Read: cerca un campo per id
	    public List<Campo> getCampi();          // Read: tutti i campi
	    public boolean eliminaCampo(Campo c);   // Delete: cancella un campo
		public boolean aggiornaCampo(Campo modificato);
	}