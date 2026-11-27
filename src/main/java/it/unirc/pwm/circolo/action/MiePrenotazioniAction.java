package it.unirc.pwm.circolo.action;

import java.util.List;
import java.util.Map;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.PrenotazioneDAO;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOFactory;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.model.Prenotazione;

public class MiePrenotazioniAction extends ActionSupport {

	private List<Prenotazione> prenotazioni; // quelle che organizzo io
	private List<Prenotazione> partecipazioni; // le partite aperte a cui mi sono unito
	private String avviso; // messaggio lasciato da un'altra action (es. "Lascia la partita")

	@Override
	public String execute() {
		Map<String, Object> sessione = ActionContext.getContext().getSession();
		Giocatore giocatore = (Giocatore) sessione.get("giocatore");
		if (giocatore == null)
			return LOGIN;

		PrenotazioneDAO dao = PrenotazioneDAOFactory.getDAO();
		prenotazioni = dao.getPrenotazioniDi(giocatore);
		partecipazioni = dao.getPartecipazioniDi(giocatore);

		// remove: lo leggo e lo tolgo, così compare una volta sola
		avviso = (String) sessione.remove("avviso");
		return SUCCESS;
	}

	// per la JSP: non partecipa a nessuna partita?
	public boolean isNessunaPartecipazione() {
		return partecipazioni == null || partecipazioni.isEmpty();
	}

	public List<Prenotazione> getPrenotazioni() {
		return prenotazioni;
	}

	public List<Prenotazione> getPartecipazioni() {
		return partecipazioni;
	}

	public String getAvviso() {
		return avviso;
	}
}