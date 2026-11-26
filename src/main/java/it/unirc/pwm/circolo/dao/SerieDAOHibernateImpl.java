package it.unirc.pwm.circolo.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import it.unirc.pwm.circolo.model.Serie;
import it.unirc.pwm.circolo.util.HibernateUtil;

public class SerieDAOHibernateImpl implements SerieDAO {

	// come salvaPrenotazione: grazie al cascade salva anche tutte le prenotazioni
	@Override
	public boolean salvaSerie(Serie s) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = null;
		try {
			tx = session.beginTransaction();
			session.persist(s);
			tx.commit();
			return true;
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
			return false;
		} finally {
			session.close();
		}
	}

	// come getPrenotazione: è una lettura, quindi niente transazione
	@Override
	public Serie getSerie(int id) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			return session.find(Serie.class, id);
		} finally {
			session.close();
		}
	}

	// come eliminaPrenotazione: grazie al cascade cancella anche tutte le
	// prenotazioni
	@Override
	public boolean eliminaSerie(int id) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = null;
		try {
			tx = session.beginTransaction();
			Serie daEliminare = session.find(Serie.class, id);
			if (daEliminare == null) {
				tx.rollback();
				return false;
			}
			session.remove(daEliminare);
			tx.commit();
			return true;
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
			return false;
		} finally {
			session.close();
		}
	}
}