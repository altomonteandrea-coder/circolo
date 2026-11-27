package it.unirc.pwm.circolo.action;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.CampoDAOFactory;
import it.unirc.pwm.circolo.dao.GiocatoreDAOFactory;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOFactory;
import it.unirc.pwm.circolo.model.Campo;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.model.Prenotazione;

public class AdminPrenotazioniAction extends ActionSupport {

	// filtri (tutti facoltativi)
	private String cerca; // nome del giocatore o dell'ospite
	private int idCampo; // 0 = tutti i campi
	private boolean soloFuture; // true = nasconde le prenotazioni passate
	private String giorno; // dal calendario del form, es. "2026-12-05" (vuoto = tutti i giorni)

	private List<Prenotazione> prenotazioni;
	private List<Giocatore> giocatori; // per i suggerimenti nella casella di ricerca
	private List<Campo> campi; // per il menù dei campi

	private String avviso; // messaggio lasciato da un'altra action (es. partecipante tolto)

	@Override
	public String execute() {
		Map<String, Object> sessione = ActionContext.getContext().getSession();
		if (sessione.get("admin") == null)
			return LOGIN;

		// messaggio "flash": lo leggo e lo tolgo, così compare una volta sola
		avviso = (String) sessione.remove("avviso");

		// il giorno arriva come testo: lo trasformo in data solo se è stato scelto
		LocalDate data = (giorno == null || giorno.isEmpty()) ? null : LocalDate.parse(giorno);

		prenotazioni = PrenotazioneDAOFactory.getDAO().cercaPrenotazioni(cerca, idCampo, soloFuture, data);
		giocatori = GiocatoreDAOFactory.getDAO().getGiocatori();
		campi = CampoDAOFactory.getDAO().getCampi();
		return SUCCESS;
	}

	// per la JSP: la ricerca non ha trovato niente?
	public boolean isNessunRisultato() {
		return prenotazioni == null || prenotazioni.isEmpty();
	}

	// per la JSP: c'è almeno un filtro attivo? (per mostrare "Mostra tutte")
	public boolean isFiltriAttivi() {
		return (cerca != null && !cerca.trim().isEmpty()) || idCampo > 0 || soloFuture
				|| (giorno != null && !giorno.isEmpty());
	}

	public String getAvviso() {
		return avviso;
	}

	public String getCerca() {
		return cerca;
	}

	public void setCerca(String cerca) {
		this.cerca = cerca;
	}

	public int getIdCampo() {
		return idCampo;
	}

	public void setIdCampo(int idCampo) {
		this.idCampo = idCampo;
	}

	public boolean isSoloFuture() {
		return soloFuture;
	}

	public void setSoloFuture(boolean soloFuture) {
		this.soloFuture = soloFuture;
	}

	public String getGiorno() {
		return giorno;
	}

	public void setGiorno(String giorno) {
		this.giorno = giorno;
	}

	public List<Prenotazione> getPrenotazioni() {
		return prenotazioni;
	}

	public List<Giocatore> getGiocatori() {
		return giocatori;
	}

	public List<Campo> getCampi() {
		return campi;
	}
}