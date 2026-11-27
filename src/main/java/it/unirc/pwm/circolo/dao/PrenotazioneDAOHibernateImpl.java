package it.unirc.pwm.circolo.dao;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.query.Query;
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

	// ricerca dell'admin con filtri facoltativi: nome, campo, solo future
	// la query si costruisce aggiungendo un pezzo per ogni filtro compilato

	public List<Prenotazione> cercaPrenotazioni(String testo, int idCampo, boolean soloFuture, LocalDate giorno) {
		boolean conTesto = testo != null && !testo.trim().isEmpty();

		StringBuilder hql = new StringBuilder("select p from Prenotazione p left join p.organizzatore o where 1=1");
		if (conTesto)
			hql.append(" and (lower(concat(o.nome, ' ', o.cognome)) like :t or lower(p.nomeOspite) like :t)");
		if (idCampo > 0)
			hql.append(" and p.campo.id = :campo");
		if (soloFuture)
			hql.append(" and p.data >= :oggi");
		if (giorno != null)
			hql.append(" and p.data = :giorno");
		hql.append(" order by p.data, p.oraInizio");

		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			Query<Prenotazione> query = session.createQuery(hql.toString(), Prenotazione.class);
			// i parametri si impostano solo per i pezzi aggiunti
			if (conTesto)
				query.setParameter("t", "%" + testo.trim().toLowerCase() + "%");
			if (idCampo > 0)
				query.setParameter("campo", idCampo);
			if (soloFuture)
				query.setParameter("oggi", LocalDate.now());
			if (giorno != null)
				query.setParameter("giorno", giorno);
			return query.list();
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

	// ---------- statistiche per l'admin (query di aggregazione) ----------

	// [numero di prenotazioni, incasso totale]
	@Override
	public Object[] getTotali() {
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			return session.createQuery("select count(p), sum(p.prezzo) from Prenotazione p", Object[].class)
					.getSingleResult();
		} finally {
			session.close();
		}
	}

	// per ogni campo: [nome, numero di prenotazioni, incasso], dal più usato
	@Override
	public List<Object[]> getStatistichePerCampo() {
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			return session.createQuery("select p.campo.nome, count(p), sum(p.prezzo) from Prenotazione p "
					+ "group by p.campo.nome order by count(p) desc", Object[].class).list();
		} finally {
			session.close();
		}
	}

	// le 5 ore di inizio più prenotate: [ora, numero]
	@Override
	public List<Object[]> getOrePiuRichieste() {
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			return session.createQuery(
					"select p.oraInizio, count(p) from Prenotazione p " + "group by p.oraInizio order by count(p) desc",
					Object[].class).setMaxResults(5).list();
		} finally {
			session.close();
		}
	}

	// i 5 giocatori con più prenotazioni a loro nome: [nome, cognome, numero]
	@Override
	public List<Object[]> getGiocatoriPiuAttivi() {
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			return session.createQuery(
					"select o.nome, o.cognome, count(p) from Prenotazione p "
							+ "join p.organizzatore o group by o.id, o.nome, o.cognome order by count(p) desc",
					Object[].class).setMaxResults(5).list();
		} finally {
			session.close();
		}
	}
}