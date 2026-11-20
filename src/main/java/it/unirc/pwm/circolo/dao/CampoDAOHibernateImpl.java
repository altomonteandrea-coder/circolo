package it.unirc.pwm.circolo.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import it.unirc.pwm.circolo.model.Campo;
import it.unirc.pwm.circolo.util.HibernateUtil;

public class CampoDAOHibernateImpl implements CampoDAO {

	@Override
	public boolean salvaCampo(Campo c) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = null;
		try {
			tx = session.beginTransaction();
			session.persist(c);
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
	public Campo getCampo(int id) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			return session.find(Campo.class, id);
		} finally {
			session.close();
		}
	}

	@Override
	public List<Campo> getCampi() {
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			return session.createQuery("from Campo", Campo.class).list();
		} finally {
			session.close();
		}
	}

	@Override
	public boolean eliminaCampo(Campo c) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = null;
		try {
			tx = session.beginTransaction();
			Campo daEliminare = session.find(Campo.class, c.getId());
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

	@Override
	public boolean aggiornaCampo(Campo c) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = null;
		try {
			tx = session.beginTransaction();
			Campo esistente = session.find(Campo.class, c.getId());
			if (esistente == null) {
				tx.rollback();
				return false;
			}
			session.merge(c);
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