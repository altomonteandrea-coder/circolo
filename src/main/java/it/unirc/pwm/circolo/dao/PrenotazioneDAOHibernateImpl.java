package it.unirc.pwm.circolo.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import it.unirc.pwm.circolo.model.Prenotazione;
import it.unirc.pwm.circolo.util.HibernateUtil;

public class PrenotazioneDAOHibernateImpl implements PrenotazioneDAO {

	@Override
	public boolean salvaPrenotazione(Prenotazione p) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = null;
		try {
			tx = session.beginTransaction();
			session.persist(p);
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
	public Prenotazione getPrenotazione(int id) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			return session.find(Prenotazione.class, id);
		} finally {
			session.close();
		}
	}

	@Override
	public List<Prenotazione> getPrenotazioni() {
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			return session.createQuery("from Prenotazione", Prenotazione.class).list();
		} finally {
			session.close();
		}
	}

	@Override
	public boolean eliminaPrenotazione(Prenotazione p) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = null;
		try {
			tx = session.beginTransaction();
			Prenotazione daEliminare = session.find(Prenotazione.class, p.getId());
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
	public boolean aggiornaPrenotazione(Prenotazione p) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = null;
		try {
			tx = session.beginTransaction();
			Prenotazione esistente = session.find(Prenotazione.class, p.getId());
			if (esistente == null) {
				tx.rollback();
				return false;
			}
			session.merge(p);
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