package it.unirc.pwm.circolo.action;

import java.util.List;
import java.util.Map;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.GiocatoreDAOFactory;
import it.unirc.pwm.circolo.dao.PrenotazioneDAO;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOFactory;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.model.Prenotazione;

public class PartiteAperteAction extends ActionSupport {

	private List<Prenotazione> partite;
	private List<Giocatore> giocatori; // per il gestore e per l'organizzatore: chi si può aggiungere
	private String avviso; // messaggio lasciato da PartecipaAction (se c'è)

	@Override
	public String execute() {
		PrenotazioneDAO dao = PrenotazioneDAOFactory.getDAO();
		partite = dao.getPartiteAperte();

		Map<String, Object> sessione = ActionContext.getContext().getSession();
		if (sessione.get("admin") != null || sessione.get("giocatore") != null)
			giocatori = GiocatoreDAOFactory.getDAO().getGiocatori();

		// remove: lo leggo e lo tolgo, così compare una volta sola
		avviso = (String) sessione.remove("avviso");
		return SUCCESS;
	}

	public List<Prenotazione> getPartite() {
		return partite;
	}

	public List<Giocatore> getGiocatori() {
		return giocatori;
	}

	public String getAvviso() {
		return avviso;
	}

	// per la JSP: true se non c'è nessuna partita aperta
	public boolean isNessunaPartita() {
		return partite == null || partite.isEmpty();
	}
}