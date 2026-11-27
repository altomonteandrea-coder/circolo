package it.unirc.pwm.circolo.action;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.PrenotazioneDAO;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOFactory;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.model.Prenotazione;

public class DisdiciAction extends ActionSupport {

	private int id; // arriva dal link: disdici.action?id=5

	@Override
	public String execute() {
		Giocatore giocatore = (Giocatore) ActionContext.getContext().getSession().get("giocatore");
		if (giocatore == null)
			return LOGIN;

		PrenotazioneDAO dao = PrenotazioneDAOFactory.getDAO();
		Prenotazione p = dao.getPrenotazione(id);

		// si può disdire solo una prenotazione che esiste, è propria
		// e mancano ancora almeno 1 ora all'inizio (il gestore invece usa adminElimina,
		// senza limiti)
		if (p != null && p.getOrganizzatore() != null && p.getOrganizzatore().getId() == giocatore.getId()
				&& p.disdicibile())
			dao.eliminaPrenotazione(p);

		return SUCCESS;
	}

	public void setId(int id) {
		this.id = id;
	}
}