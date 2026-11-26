package it.unirc.pwm.circolo.json;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.PrenotazioneDAOFactory;
import it.unirc.pwm.circolo.model.Prenotazione;

// restituisce le partite aperte in formato JSON, per l'app Android
public class PartiteAperteJsonAction extends ActionSupport {

	private List<PartitaJson> partite = new ArrayList<>();

	@Override
	public String execute() {
		for (Prenotazione p : PrenotazioneDAOFactory.getDAO().getPartiteAperte())
			partite.add(new PartitaJson(p)); // trasformo ogni prenotazione nel suo DTO
		return SUCCESS;
	}

	public List<PartitaJson> getPartite() {
		return partite;
	}
}