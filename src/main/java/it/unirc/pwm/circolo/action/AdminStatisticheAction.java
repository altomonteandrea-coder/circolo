package it.unirc.pwm.circolo.action;

import java.util.List;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.PrenotazioneDAO;
import it.unirc.pwm.circolo.dao.PrenotazioneDAOFactory;

public class AdminStatisticheAction extends ActionSupport {

	private Object[] totali; // [numero prenotazioni, incasso]
	private List<Object[]> perCampo; // [nome campo, numero, incasso]
	private List<Object[]> ore; // [ora, numero]
	private List<Object[]> giocatori; // [nome, cognome, numero]

	@Override
	public String execute() {
		if (ActionContext.getContext().getSession().get("admin") == null)
			return LOGIN;

		PrenotazioneDAO dao = PrenotazioneDAOFactory.getDAO();
		totali = dao.getTotali();
		perCampo = dao.getStatistichePerCampo();
		ore = dao.getOrePiuRichieste();
		giocatori = dao.getGiocatoriPiuAttivi();
		return SUCCESS;
	}

	public Object[] getTotali() {
		return totali;
	}

	public List<Object[]> getPerCampo() {
		return perCampo;
	}

	public List<Object[]> getOre() {
		return ore;
	}

	public List<Object[]> getGiocatori() {
		return giocatori;
	}
}