package it.unirc.pwm.circolo.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.util.HibernateUtil;

public class GiocatoreDAOHibernateImpl implements GiocatoreDAO {

	@Override
	public boolean salvaGiocatore(Giocatore g) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = null;
		try {
			tx = session.beginTransaction();
			session.persist(g);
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
	public Giocatore getGiocatore(int id) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			return session.find(Giocatore.class, id);
		} finally {
			session.close();
		}
	}

	@Override
	public List<Giocatore> getGiocatori() {
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			return session.createQuery("from Giocatore", Giocatore.class).list();
		} finally {
			session.close();
		}
	}

	@Override
	public boolean eliminaGiocatore(Giocatore g) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = null;
		try {
			tx = session.beginTransaction();
			Giocatore daEliminare = session.find(Giocatore.class, g.getId());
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
	public boolean aggiornaGiocatore(Giocatore modificato) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = null;
		try {
			tx = session.beginTransaction();
			Giocatore esistente = session.find(Giocatore.class, modificato.getId());
			if (esistente == null) {
				tx.rollback();
				return false;
			}
			session.merge(modificato);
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
	public Giocatore getGiocatoreByEmail(String email) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			return session.createQuery("from Giocatore where email = :email", Giocatore.class)
					.setParameter("email", email).uniqueResult();
		} finally {
			session.close();
		}
	}
}