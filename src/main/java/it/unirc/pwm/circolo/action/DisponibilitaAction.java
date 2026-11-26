package it.unirc.pwm.circolo.action;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.CampoDAOFactory;
import it.unirc.pwm.circolo.dao.PrenotazioneDAO;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOFactory;
import it.unirc.pwm.circolo.model.Campo;

public class DisponibilitaAction extends ActionSupport {

	private String data; // arriva dal form; se manca, oggi
	private List<Campo> campi; // le colonne
	private List<Fascia> fasce = new ArrayList<>(); // le righe

	@Override
	public String execute() {
		if (data == null || data.isEmpty())
			data = LocalDate.now().toString();
		LocalDate giorno = LocalDate.parse(data);

		campi = CampoDAOFactory.getDAO().getCampi();
		PrenotazioneDAO dao = PrenotazioneDAOFactory.getDAO();

		// una riga ogni 30 minuti, dalle 9:00 alle 21:00
		for (LocalTime t = LocalTime.of(9, 0); !t.isAfter(LocalTime.of(21, 0)); t = t.plusMinutes(30)) {
			Fascia f = new Fascia(t.toString());

			// una casella per ogni campo
			for (Campo c : campi) {
				if (LocalDateTime.of(giorno, t).isBefore(LocalDateTime.now()))
					f.getStati().add("passato");
				else if (!c.apertoIl(giorno))
					f.getStati().add(c.getMotivoChiusura() == null ? "chiuso" : "chiuso: " + c.getMotivoChiusura());
				else if (dao.campoLibero(c, giorno, t, 30))
					f.getStati().add("libero");
				else
					f.getStati().add("occupato");
			}

			fasce.add(f);
		}
		return SUCCESS;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	// solo per mostrarla nel titolo: 12/12/2026
	public String getDataItaliana() {
		return LocalDate.parse(data).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
	}

	public List<Campo> getCampi() {
		return campi;
	}

	public List<Fascia> getFasce() {
		return fasce;
	}
}