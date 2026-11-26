package it.unirc.pwm.circolo.dao;

public class PrenotazioneDAOFactory {

	private static PrenotazioneDAO dao = null; // un solo DAO, creato la prima volta che serve

	private PrenotazioneDAOFactory() {
		// costruttore privato: nessuno può fare new PrenotazioneDAOFactory()
	}

	public static PrenotazioneDAO getDAO() {
		if (dao == null)
			dao = new PrenotazioneDAOHibernateImpl();
		return dao;
	}
}