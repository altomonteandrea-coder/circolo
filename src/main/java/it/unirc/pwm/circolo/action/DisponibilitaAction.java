package it.unirc.pwm.circolo.action;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.CampoDAOFactory;
import it.unirc.pwm.circolo.dao.PrenotazioneDAO;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOFactory;
import it.unirc.pwm.circolo.model.Campo;

public class DisponibilitaAction extends ActionSupport {

	// arrivano dal form o dai link
	private String data; // un giorno qualsiasi della settimana da mostrare (se manca, oggi)
	private int idCampo; // il campo da mostrare (se manca, il primo)

	// servono alla JSP
	private List<Campo> campi; // per il menù dei campi
	private LocalDate lunedi; // primo giorno della settimana mostrata
	private List<LocalDate> giorni = new ArrayList<>(); // le 7 colonne
	private List<Fascia> fasce = new ArrayList<>(); // le righe: un orario, 7 caselle

	@Override
	public String execute() {
		LocalDate scelto = (data == null || data.isEmpty()) ? LocalDate.now() : LocalDate.parse(data);
		lunedi = scelto.with(DayOfWeek.MONDAY); // la settimana parte sempre dal lunedì
		for (int i = 0; i < 7; i++)
			giorni.add(lunedi.plusDays(i));
		data = lunedi.toString();

		campi = CampoDAOFactory.getDAO().getCampi();
		if (campi.isEmpty())
			return SUCCESS;
		Campo campo = (idCampo > 0) ? CampoDAOFactory.getDAO().getCampo(idCampo) : campi.get(0);
		idCampo = campo.getId();

		PrenotazioneDAO dao = PrenotazioneDAOFactory.getDAO();

		// una riga ogni 30 minuti, dalle 9:00 alle 21:00
		for (LocalTime t = LocalTime.of(9, 0); !t.isAfter(LocalTime.of(21, 0)); t = t.plusMinutes(30)) {
			Fascia f = new Fascia(t.toString());

			// una casella per ogni giorno della settimana
			for (LocalDate giorno : giorni) {
				if (LocalDateTime.of(giorno, t).isBefore(LocalDateTime.now()))
					f.getStati().add("passato");
				else if (!campo.apertoIl(giorno))
					f.getStati().add("chiuso");
				else if (dao.campoLibero(campo, giorno, t, 30))
					f.getStati().add("libero");
				else
					f.getStati().add("occupato");
			}

			fasce.add(f);
		}
		return SUCCESS;
	}

	// intestazioni delle colonne: "lun 23/11"
	public List<String> getIntestazioni() {
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("EEE dd/MM", Locale.ITALIAN);
		List<String> intestazioni = new ArrayList<>();
		for (LocalDate g : giorni)
			intestazioni.add(g.format(formato));
		return intestazioni;
	}

	// le stesse date nel formato del form (2026-11-23), per i link "libero"
	public List<String> getGiorniIso() {
		List<String> iso = new ArrayList<>();
		for (LocalDate g : giorni)
			iso.add(g.toString());
		return iso;
	}

	// "23/11 – 29/11/2026"
	public String getPeriodo() {
		return lunedi.format(DateTimeFormatter.ofPattern("dd/MM")) + " – "
				+ lunedi.plusDays(6).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
	}

	public String getSettimanaPrima() {
		return lunedi.minusWeeks(1).toString();
	}

	public String getSettimanaDopo() {
		return lunedi.plusWeeks(1).toString();
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public int getIdCampo() {
		return idCampo;
	}

	public void setIdCampo(int idCampo) {
		this.idCampo = idCampo;
	}

	public List<Campo> getCampi() {
		return campi;
	}

	public List<Fascia> getFasce() {
		return fasce;
	}
}