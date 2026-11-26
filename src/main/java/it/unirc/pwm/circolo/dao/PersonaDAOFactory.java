package it.unirc.pwm.circolo.dao;

public class PersonaDAOFactory {

	private static PersonaDAO dao = null; // un solo DAO, creato la prima volta che serve

	private PersonaDAOFactory() {
		// costruttore privato: nessuno può fare new PersonaDAOFactory()
	}

	public static PersonaDAO getDAO() {
		if (dao == null)
			dao = new PersonaDAOHibernateImpl();
		return dao;
	}
}