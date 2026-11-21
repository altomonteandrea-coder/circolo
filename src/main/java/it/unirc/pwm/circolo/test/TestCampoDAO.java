package it.unirc.pwm.circolo.test;

import it.unirc.pwm.circolo.dao.CampoDAO;
import it.unirc.pwm.circolo.dao.CampoDAOHibernateImpl;
import it.unirc.pwm.circolo.model.Campo;
import it.unirc.pwm.circolo.model.CampoTennis;
import it.unirc.pwm.circolo.util.HibernateUtil;

public class TestCampoDAO {

	public static void main(String[] args) {
		CampoDAO dao = new CampoDAOHibernateImpl();

		// aggiungo il campo in erba sintetica (lanciare UNA volta sola)
		CampoTennis t1 = new CampoTennis();
		t1.setNome("Tennis 1");
		t1.setAttivo(true);
		t1.setTariffa60(20);
		t1.setTariffa90(28);
		t1.setSuperficie("erba sintetica");
		t1.setSupplementoLuci(5);
		System.out.println("Tennis 1 salvato? " + dao.salvaCampo(t1));

		// controllo: tutti i campi
		System.out.println("Tutti i campi:");
		for (Campo c : dao.getCampi())
			System.out.println("  " + c);

		HibernateUtil.getSessionFactory().close();
	}
}