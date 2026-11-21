package it.unirc.pwm.circolo.dao;

import it.unirc.pwm.circolo.model.Persona;

public interface PersonaDAO {
	public Persona getPersonaByEmail(String email);
}