package it.unirc.pwm.circolo.dao;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import it.unirc.pwm.circolo.model.Campo;
import it.unirc.pwm.circolo.model.Giocatore;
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
			return session.createQuery("from Prenotazione order by data, oraInizio", Prenotazione.class).list();
		} finally {
			session.close();
		}
	}

	@Override
	public List<Prenotazione> getPrenotazioniDi(Giocatore g) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			return session.createQuery("from Prenotazione where organizzatore.id = :id order by data, oraInizio",
					Prenotazione.class).setParameter("id", g.getId()).list();
		} finally {
			session.close();
		}
	}

	// le partite a cui un giocatore partecipa (relazione N:M, attraverso la tabella
	// partecipazione)
	@Override
	public List<Prenotazione> getPartecipazioniDi(Giocatore g) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			return session.createQuery(
					"select p from Prenotazione p join p.partecipanti g where g.id = :id order by p.data, p.oraInizio",
					Prenotazione.class).setParameter("id", g.getId()).list();
		} finally {
			session.close();
		}
	}

	// la prima partita non ancora iniziata, tra quelle che organizza e quelle a cui
	// partecipa
	@Override
	public Prenotazione getProssimaPartita(Giocatore g) {
		List<Prenotazione> tutte = new ArrayList<>(getPrenotazioniDi(g));
		tutte.addAll(getPartecipazioniDi(g));

		Prenotazione prossima = null;
		for (Prenotazione p : tutte) {
			if (p.giaIniziata())
				continue;
			if (prossima == null || inizio(p).isBefore(inizio(prossima)))
				prossima = p;
		}
		return prossima;
	}

	private LocalDateTime inizio(Prenotazione p) {
		return LocalDateTime.of(p.getData(), p.getOraInizio());
	}

	@Override
	public List<Prenotazione> getPartiteAperte() {
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			List<Prenotazione> lista = session
					.createQuery("from Prenotazione where postiLiberi > 0 and data >= :oggi order by data, oraInizio",
							Prenotazione.class)
					.setParameter("oggi", LocalDate.now()).list();
			// tolgo le partite di oggi già iniziate
			lista.removeIf(p -> p.giaIniziata());
			return lista;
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
			// se fa parte di una serie, la tolgo prima dalla serie,
			// altrimenti il cascade della serie la rimetterebbe a posto
			if (daEliminare.getSerie() != null)
				daEliminare.getSerie().getPrenotazioni().remove(daEliminare);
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

	// controllo per una prenotazione nuova: non c'è niente da ignorare
	@Override
	public boolean campoLibero(Campo campo, LocalDate data, LocalTime inizio, int durata) {
		return campoLibero(campo, data, inizio, durata, 0);
	}

	// controllo che ignora la prenotazione che si sta modificando
	@Override
	public boolean campoLibero(Campo campo, LocalDate data, LocalTime inizio, int durata, int idDaIgnorare) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			List<Prenotazione> esistenti = session
					.createQuery("from Prenotazione where campo.id = :idCampo and data = :data", Prenotazione.class)
					.setParameter("idCampo", campo.getId()).setParameter("data", data).list();

			LocalTime fineNuova = inizio.plusMinutes(durata);
			for (Prenotazione p : esistenti) {
				if (p.getId() == idDaIgnorare)
					continue; // è la prenotazione che sto modificando
				LocalTime inizioEsistente = p.getOraInizio();
				LocalTime fineEsistente = inizioEsistente.plusMinutes(p.getDurata());
				if (inizio.isBefore(fineEsistente) && inizioEsistente.isBefore(fineNuova)) {
					return false;
				}
			}
			return true;
		} finally {
			session.close();
		}
	}
}