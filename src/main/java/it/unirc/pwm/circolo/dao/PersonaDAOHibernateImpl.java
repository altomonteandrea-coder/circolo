package it.unirc.pwm.circolo.dao;

import org.hibernate.Session;

import it.unirc.pwm.circolo.model.Persona;
import it.unirc.pwm.circolo.util.HibernateUtil;

public class PersonaDAOHibernateImpl implements PersonaDAO {

	@Override
	public Persona getPersonaByEmail(String email) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			return session.createQuery("from Persona where email = :email", Persona.class).setParameter("email", email)
					.uniqueResult();
		} finally {
			session.close();
		}
		
	}
}