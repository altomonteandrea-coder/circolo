package it.unirc.pwm.circolo.action;

import java.util.Map;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.PrenotazioneDAO;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOFactory;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.model.Prenotazione;

// il gestore o l'organizzatore tolgono qualcuno da una partita aperta
// (il contrario di "Aggiungi"; riusa la logica di "Lascia la partita")
public class RimuoviPartecipanteAction extends ActionSupport {

	private int id; // la partita
	private int idGiocatore; // il giocatore registrato da togliere
	private boolean ospiti; // true = togli tutti gli ospiti
	private String da; // "admin" se si arriva da Tutte le prenotazioni

	private Map<String, Object> sessione;

	@Override
	public String execute() {
		sessione = ActionContext.getContext().getSession();
		boolean admin = sessione.get("admin") != null;
		Giocatore loggato = (Giocatore) sessione.get("giocatore");
		if (!admin && loggato == null)
			return LOGIN;

		PrenotazioneDAO dao = PrenotazioneDAOFactory.getDAO();
		Prenotazione p = dao.getPrenotazione(id);
		if (p == null)
			return esito("Partita non trovata");

		boolean organizzatore = loggato != null && p.getOrganizzatore() != null
				&& p.getOrganizzatore().getId() == loggato.getId();
		if (!admin && !organizzatore)
			return esito("Solo il gestore o l'organizzatore possono togliere giocatori");

		// caso 1: togliere tutti gli ospiti (sono salvati come testo, es. "Mario,
		// Luca")
		if (ospiti) {
			if (p.getOspitiPartita() == null)
				return esito("Non ci sono ospiti da togliere");
			int quanti = p.getOspitiPartita().split(",").length; // quanti nomi ci sono
			p.setOspitiPartita(null);
			p.setPostiLiberi(p.getPostiLiberi() + quanti);
			dao.aggiornaPrenotazione(p);
			return esito("Ospiti tolti dalla partita: " + quanti + " posti di nuovo liberi");
		}

		// caso 2: togliere un giocatore registrato (confronto sugli id, come in
		// LasciaPartitaAction)
		String nome = "Il giocatore";
		for (Giocatore g : p.getPartecipanti()) {
			if (g.getId() == idGiocatore)
				nome = g.getNome();
		}
		boolean tolto = p.getPartecipanti().removeIf(g -> g.getId() == idGiocatore);
		if (!tolto)
			return esito("Questo giocatore non partecipa alla partita");

		p.setPostiLiberi(p.getPostiLiberi() + 1); // il posto torna libero
		dao.aggiornaPrenotazione(p);
		return esito(nome + " tolto dalla partita: il posto è di nuovo libero");
	}

	// lascio il messaggio in sessione e torno alla pagina da cui si è partiti
	private String esito(String testo) {
		sessione.put("avviso", testo);
		return "admin".equals(da) ? "admin" : SUCCESS;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setIdGiocatore(int idGiocatore) {
		this.idGiocatore = idGiocatore;
	}

	public void setOspiti(boolean ospiti) {
		this.ospiti = ospiti;
	}

	public void setDa(String da) {
		this.da = da;
	}
}