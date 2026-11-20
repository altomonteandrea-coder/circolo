package it.unirc.pwm.circolo.test;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import it.unirc.pwm.circolo.model.Campo;
import it.unirc.pwm.circolo.util.HibernateUtil;

public class TestCampo {

    public static void main(String[] args) {

        // 1. Creo un oggetto Campo normale, in Java
        Campo campo = new Campo();
        campo.setNome("Padel 1");
        campo.setAttivo(true);

        // 2. Lo salvo nel database
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.persist(campo);
            tx.commit();
            System.out.println("Salvato: " + campo);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }

        // 3. Rileggo tutti i campi dal database
        Session session2 = HibernateUtil.getSessionFactory().openSession();
        List<Campo> campi = session2.createQuery("from Campo", Campo.class).list();
        for (Campo c : campi) {
            System.out.println("Letto dal DB: " + c);
        }
        session2.close();

        HibernateUtil.getSessionFactory().close();
    }
}