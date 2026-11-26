package it.unirc.pwm.circolo.dao;

public class SerieDAOFactory {

	private static SerieDAO dao = null; // un solo DAO, creato la prima volta che serve

	private SerieDAOFactory() {
		// costruttore privato: nessuno può fare new SerieDAOFactory()
	}

	public static SerieDAO getDAO() {
		if (dao == null)
			dao = new SerieDAOHibernateImpl();
		return dao;
	}
}