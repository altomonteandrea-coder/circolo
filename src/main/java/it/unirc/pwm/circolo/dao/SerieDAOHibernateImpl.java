package it.unirc.pwm.circolo.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import it.unirc.pwm.circolo.model.Serie;
import it.unirc.pwm.circolo.util.HibernateUtil;

public class SerieDAOHibernateImpl implements SerieDAO {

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

	@Override
	public Serie getSerie(int id) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			return session.createQuery("from Serie s left join fetch s.prenotazioni where s.id = :id", Serie.class)
					.setParameter("id", id).uniqueResult();
		} finally {
			session.close();
		}
	}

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