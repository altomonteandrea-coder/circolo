package it.unirc.pwm.circolo.test;

import java.time.LocalDate;
import java.time.LocalTime;

import it.unirc.pwm.circolo.dao.CampoDAO;
import it.unirc.pwm.circolo.dao.CampoDAOHibernateImpl;
import it.unirc.pwm.circolo.dao.GiocatoreDAO;
import it.unirc.pwm.circolo.dao.GiocatoreDAOHibernateImpl;
import it.unirc.pwm.circolo.dao.PrenotazioneDAO;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOHibernateImpl;
import it.unirc.pwm.circolo.model.Campo;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.model.Prenotazione;
import it.unirc.pwm.circolo.util.HibernateUtil;

public class TestPrenotazioneDAO {

	public static void main(String[] args) {
		CampoDAO campoDao = new CampoDAOHibernateImpl();
		GiocatoreDAO giocatoreDao = new GiocatoreDAOHibernateImpl();
		PrenotazioneDAO prenotazioneDao = new PrenotazioneDAOHibernateImpl();

		// 1. leggo dal database il campo e il giocatore
		Campo campo = campoDao.getCampo(1);
		Giocatore andrea = giocatoreDao.getGiocatoreByEmail("andrea@mail.it");
		System.out.println("Campo: " + campo);
		System.out.println("Giocatore: " + andrea);

		// 2. creo la prenotazione e la collego a loro
		Prenotazione p = new Prenotazione();
		p.setData(LocalDate.of(2026, 12, 15));
		p.setOraInizio(LocalTime.of(18, 30));
		p.setDurata(90);
		p.setPrezzo(campo.getTariffa90());
		p.setCampo(campo);
		p.setOrganizzatore(andrea);
		System.out.println("Salvata? " + prenotazioneDao.salvaPrenotazione(p));

		// 3. rileggo tutte le prenotazioni
		System.out.println("Prenotazioni:");
		for (Prenotazione pr : prenotazioneDao.getPrenotazioni())
			System.out.println("  " + pr);

		HibernateUtil.getSessionFactory().close();
	}
}