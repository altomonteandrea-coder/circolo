package it.unirc.pwm.circolo.action;

import java.util.Map;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.PrenotazioneDAOFactory;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.model.Prenotazione;

public class HomeAction extends ActionSupport {

	private Giocatore giocatore;
	private Prenotazione prossima; // null se non ha partite in programma

	@Override
	public String execute() {
		Map<String, Object> sessione = ActionContext.getContext().getSession();
		if (sessione.get("admin") != null)
			return "admin"; // il gestore ha la sua pagina
		giocatore = (Giocatore) sessione.get("giocatore");
		if (giocatore == null)
			return LOGIN;

		prossima = PrenotazioneDAOFactory.getDAO().getProssimaPartita(giocatore);
		return SUCCESS;
	}

	public Giocatore getGiocatore() {
		return giocatore;
	}

	public Prenotazione getProssima() {
		return prossima;
	}

	// proporre di ripeterla? solo se la organizza lui e non è già una serie
	// settimanale
	public boolean isPuoRipetere() {
		return prossima != null && prossima.getSerie() == null && prossima.getOrganizzatore() != null
				&& prossima.getOrganizzatore().getId() == giocatore.getId();
	}

	// la stessa partita una settimana dopo, nel formato del form (2026-12-19)
	public String getSettimanaDopo() {
		return prossima.getData().plusWeeks(1).toString();
	}

	// per la nota sulla regola di disdetta
	public int getOrePreavviso() {
		return Prenotazione.ORE_PREAVVISO;
	}

}