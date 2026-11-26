package it.unirc.pwm.circolo.json;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.GiocatoreDAOFactory;
import it.unirc.pwm.circolo.dao.PrenotazioneDAO;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOFactory;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.model.Prenotazione;

public class MiePartiteJsonAction extends ActionSupport {

	private int idGiocatore; // arriva dall'app
	private List<PartitaJson> partite = new ArrayList<>(); // va nel JSON

	@Override
	public String execute() {
		Giocatore giocatore = GiocatoreDAOFactory.getDAO().getGiocatore(idGiocatore);
		if (giocatore == null)
			return SUCCESS; // lista vuota

		PrenotazioneDAO dao = PrenotazioneDAOFactory.getDAO();
		aggiungiFuture(dao.getPrenotazioniDi(giocatore)); // quelle che organizzo
		aggiungiFuture(dao.getPartecipazioniDi(giocatore)); // quelle a cui partecipo
		return SUCCESS;
	}

	// tengo solo le partite non ancora iniziate
	private void aggiungiFuture(List<Prenotazione> lista) {
		for (Prenotazione p : lista) {
			if (!p.giaIniziata())
				partite.add(new PartitaJson(p));
		}
	}

	public void setIdGiocatore(int idGiocatore) {
		this.idGiocatore = idGiocatore;
	}

	public List<PartitaJson> getPartite() {
		return partite;
	}
}