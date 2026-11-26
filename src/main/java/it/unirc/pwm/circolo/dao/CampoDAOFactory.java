package it.unirc.pwm.circolo.dao;

public class CampoDAOFactory {

	private static CampoDAO dao = null; // un solo DAO, creato la prima volta che serve

	private CampoDAOFactory() {
		// costruttore privato: nessuno può fare new CampoDAOFactory()
	}

	public static CampoDAO getDAO() {
		if (dao == null)
			dao = new CampoDAOHibernateImpl();
		return dao;
	}
}