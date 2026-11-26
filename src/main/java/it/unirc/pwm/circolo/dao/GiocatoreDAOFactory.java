package it.unirc.pwm.circolo.dao;

public class GiocatoreDAOFactory {

	private static GiocatoreDAO dao = null; // un solo DAO, creato la prima volta che serve

	private GiocatoreDAOFactory() {
		// costruttore privato: nessuno può fare new GiocatoreDAOFactory()
	}

	public static GiocatoreDAO getDAO() {
		if (dao == null)
			dao = new GiocatoreDAOHibernateImpl();
		return dao;
	}
}