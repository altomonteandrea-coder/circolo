package it.unirc.pwm.circolo.action;

import java.util.Map;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.PrenotazioneDAO;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOHibernateImpl;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.model.Prenotazione;

public class PartecipaAction extends ActionSupport {

	private int id; // la prenotazione a cui partecipare, arriva dal link

	@Override
	public String execute() {
		// 1. il giocatore deve aver fatto il login
		Map<String, Object> sessione = ActionContext.getContext().getSession();
		Giocatore giocatore = (Giocatore) sessione.get("giocatore");
		if (giocatore == null)
			return LOGIN;

		// 2. carico la prenotazione
		PrenotazioneDAO dao = new PrenotazioneDAOHibernateImpl();
		Prenotazione p = dao.getPrenotazione(id);

		// 3. controlli
		if (p == null || p.getPostiLiberi() <= 0)
			return SUCCESS; // non esiste o è già completa
		if (p.getOrganizzatore() != null && p.getOrganizzatore().getId() == giocatore.getId())
			return SUCCESS; // l'organizzatore c'è già
		for (Giocatore g : p.getPartecipanti()) {
			if (g.getId() == giocatore.getId())
				return SUCCESS; // si è già unito
		}

		// 4. lo aggiungo, tolgo un posto e salvo
		p.getPartecipanti().add(giocatore);
		p.setPostiLiberi(p.getPostiLiberi() - 1);
		dao.aggiornaPrenotazione(p);
		return SUCCESS;
	}

	public void setId(int id) {
		this.id = id;
	}
}