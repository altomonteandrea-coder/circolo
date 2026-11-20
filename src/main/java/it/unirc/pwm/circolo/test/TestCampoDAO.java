package it.unirc.pwm.circolo.test;

import it.unirc.pwm.circolo.dao.CampoDAO;
import it.unirc.pwm.circolo.dao.CampoDAOHibernateImpl;
import it.unirc.pwm.circolo.model.Campo;
import it.unirc.pwm.circolo.model.CampoPadel;
import it.unirc.pwm.circolo.model.CampoTennis;
import it.unirc.pwm.circolo.util.HibernateUtil;

public class TestCampoDAO {

	public static void main(String[] args) {
		CampoDAO dao = new CampoDAOHibernateImpl();

		CampoPadel p = new CampoPadel();
		p.setNome("Padel 1");
		p.setAttivo(true);
		p.setTariffa60(30);
		p.setTariffa90(40);
		System.out.println("Padel salvato? " + dao.salvaCampo(p));

		CampoTennis t = new CampoTennis();
		t.setNome("Tennis Terra Rossa");
		t.setAttivo(true);
		t.setTariffa60(20);
		t.setTariffa90(28);
		t.setSuperficie("terra rossa");
		t.setSupplementoLuci(5);
		System.out.println("Tennis salvato? " + dao.salvaCampo(t));

		System.out.println("Tutti i campi:");
		for (Campo c : dao.getCampi())
			System.out.println("  " + c);

		HibernateUtil.getSessionFactory().close();
	}
}