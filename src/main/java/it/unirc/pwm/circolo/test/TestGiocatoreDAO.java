package it.unirc.pwm.circolo.test;

import it.unirc.pwm.circolo.dao.GiocatoreDAO;
import it.unirc.pwm.circolo.dao.GiocatoreDAOHibernateImpl;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.util.HibernateUtil;

public class TestGiocatoreDAO {

	public static void main(String[] args) {
		GiocatoreDAO dao = new GiocatoreDAOHibernateImpl();

		Giocatore g1 = new Giocatore();
		g1.setNome("Andrea");
		g1.setCognome("Rossi");
		g1.setEmail("andrea@mail.it");
		g1.setPassword("prova123");
		g1.setTelefono("+39 333 1234567");
		g1.setAttivo(true);
		System.out.println("Salvato? " + dao.salvaGiocatore(g1));

		System.out.println("Cerco andrea@mail.it: " + dao.getGiocatoreByEmail("andrea@mail.it"));
		System.out.println("Giocatori nel database:");
		for (Giocatore g : dao.getGiocatori())
			System.out.println("  " + g);

		HibernateUtil.getSessionFactory().close();
	}
}