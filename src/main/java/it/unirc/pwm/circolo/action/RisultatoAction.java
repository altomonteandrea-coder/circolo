package it.unirc.pwm.circolo.action;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.PrenotazioneDAO;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOFactory;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.model.Prenotazione;
import it.unirc.pwm.circolo.model.Risultato;

public class RisultatoAction extends ActionSupport {

	private int id; // la prenotazione, arriva dal link o dal campo nascosto del form
	private String punteggio; // es. "6-4 3-6 7-5"
	private Prenotazione prenotazione; // serve alla JSP per mostrare data, ora e campo

	// 1. mostra il form
	public String form() {
		prenotazione = PrenotazioneDAOFactory.getDAO().getPrenotazione(id);
		if (!puoInserire(prenotazione))
			return ritorno();
		if (prenotazione.getRisultato() != null)
			punteggio = prenotazione.getRisultato().getPunteggio(); // modifica: mostro quello vecchio
		return INPUT;
	}

	// 2. salva il risultato
	@Override
	public String execute() {
		PrenotazioneDAO dao = PrenotazioneDAOFactory.getDAO();
		prenotazione = dao.getPrenotazione(id);
		if (!puoInserire(prenotazione))
			return ritorno();

		if (punteggio == null || punteggio.isEmpty()) {
			addActionError("Scrivi il punteggio, per esempio 6-4 6-3");
			return INPUT;
		}

		Risultato r = prenotazione.getRisultato();
		if (r == null) {
			// primo inserimento: creo il risultato e collego i due lati
			r = new Risultato();
			r.setPrenotazione(prenotazione);
			prenotazione.setRisultato(r);
		}
		r.setPunteggio(punteggio);
		r.setDataInserimento(LocalDate.now());

		dao.aggiornaPrenotazione(prenotazione); // il cascade salva anche il risultato
		return ritorno();
	}

	// si può inserire il risultato? la partita deve essere già iniziata,
	// e chi lo inserisce deve essere il gestore oppure l'organizzatore
	private boolean puoInserire(Prenotazione p) {
		if (p == null)
			return false;
		if (LocalDateTime.of(p.getData(), p.getOraInizio()).isAfter(LocalDateTime.now()))
			return false; // la partita non è ancora cominciata
		Map<String, Object> sessione = ActionContext.getContext().getSession();
		if (sessione.get("admin") != null)
			return true;
		Giocatore g = (Giocatore) sessione.get("giocatore");
		return g != null && p.getOrganizzatore() != null && p.getOrganizzatore().getId() == g.getId();
	}

	// dove torno: il gestore alla sua pagina, il giocatore alla sua
	private String ritorno() {
		return ActionContext.getContext().getSession().get("admin") != null ? "admin" : SUCCESS;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getPunteggio() {
		return punteggio;
	}

	public void setPunteggio(String punteggio) {
		this.punteggio = punteggio;
	}

	public Prenotazione getPrenotazione() {
		return prenotazione;
	}
}