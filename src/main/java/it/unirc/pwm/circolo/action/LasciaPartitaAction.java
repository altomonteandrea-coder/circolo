package it.unirc.pwm.circolo.action;

import java.util.Map;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.PrenotazioneDAO;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOFactory;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.model.Prenotazione;

public class LasciaPartitaAction extends ActionSupport {

	private int id; // la partita da lasciare

	@Override
	public String execute() {
		Map<String, Object> sessione = ActionContext.getContext().getSession();
		Giocatore giocatore = (Giocatore) sessione.get("giocatore");
		if (giocatore == null)
			return LOGIN;

		PrenotazioneDAO dao = PrenotazioneDAOFactory.getDAO();
		Prenotazione p = dao.getPrenotazione(id);
		if (p == null) {
			sessione.put("avviso", "Partita non trovata");
			return SUCCESS;
		}
		if (!p.disdicibile()) {
			sessione.put("avviso", "Manca meno di " + Prenotazione.ORE_PREAVVISO
					+ " ora all'inizio: per ritirarti contatta il circolo");
			return SUCCESS;
		}

		// tolgo il giocatore confrontando gli id (Giocatore non ridefinisce equals)
		boolean tolto = p.getPartecipanti().removeIf(g -> g.getId() == giocatore.getId());
		if (!tolto) {
			sessione.put("avviso", "Non partecipi a questa partita");
			return SUCCESS;
		}

		p.setPostiLiberi(p.getPostiLiberi() + 1); // il posto torna libero per altri
		dao.aggiornaPrenotazione(p);
		sessione.put("avviso",
				"Hai lasciato la partita del " + p.getDataItaliana() + ": il posto è di nuovo disponibile");
		return SUCCESS;
	}

	public void setId(int id) {
		this.id = id;
	}
}