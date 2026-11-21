package it.unirc.pwm.circolo.test;

import java.time.LocalDate;
import java.time.LocalTime;

import it.unirc.pwm.circolo.dao.CampoDAO;
import it.unirc.pwm.circolo.dao.CampoDAOHibernateImpl;
import it.unirc.pwm.circolo.dao.PrenotazioneDAO;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOHibernateImpl;
import it.unirc.pwm.circolo.model.Campo;
import it.unirc.pwm.circolo.model.Prenotazione;
import it.unirc.pwm.circolo.util.HibernateUtil;

public class TestPrenotazioneDAO {

	public static void main(String[] args) {
		CampoDAO campoDao = new CampoDAOHibernateImpl();
		PrenotazioneDAO prenotazioneDao = new PrenotazioneDAOHibernateImpl();

		// 1. le prenotazioni che ci sono già
		System.out.println("Prenotazioni:");
		for (Prenotazione pr : prenotazioneDao.getPrenotazioni())
			System.out.println("  " + pr);

		// 2. provo quattro orari sul Padel 1, il 15 dicembre
		Campo campo = campoDao.getCampo(1);
		LocalDate giorno = LocalDate.of(2026, 12, 15);

		System.out.println("19:30 per 60? " + prenotazioneDao.campoLibero(campo, giorno, LocalTime.of(19, 30), 60));
		System.out.println("17:30 per 60? " + prenotazioneDao.campoLibero(campo, giorno, LocalTime.of(17, 30), 60));
		System.out.println("20:00 per 90? " + prenotazioneDao.campoLibero(campo, giorno, LocalTime.of(20, 0), 90));
		System.out.println("17:00 per 90? " + prenotazioneDao.campoLibero(campo, giorno, LocalTime.of(17, 0), 90));

		HibernateUtil.getSessionFactory().close();
	}
}