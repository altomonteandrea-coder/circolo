package it.unirc.pwm.circolo.action;

import java.time.LocalDate;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.CampoDAO;
import it.unirc.pwm.circolo.dao.CampoDAOFactory;
import it.unirc.pwm.circolo.model.Campo;
import it.unirc.pwm.circolo.model.Chiusura;

public class AdminChiudiCampoAction extends ActionSupport {

	private int id;
	private String motivo;
	private String dal; // es. "2026-12-01"; può restare vuota (= da subito)
	private String fino; // es. "2026-12-05"; può restare vuota (= finché non si riapre)
	private Campo campo;

	// 1. mostra il form
	public String form() {
		if (ActionContext.getContext().getSession().get("admin") == null)
			return LOGIN;
		campo = CampoDAOFactory.getDAO().getCampo(id);
		return INPUT;
	}

	// 2. chiude il campo
	@Override
	public String execute() {
		if (ActionContext.getContext().getSession().get("admin") == null)
			return LOGIN;

		CampoDAO dao = CampoDAOFactory.getDAO();
		campo = dao.getCampo(id);

		// creo la chiusura con i dati del form e la assegno al campo
		Chiusura chiusura = new Chiusura();
		chiusura.setMotivo(motivo);
		chiusura.setDal(dataOppureNull(dal));
		chiusura.setFino(dataOppureNull(fino));

		campo.setAttivo(false);
		campo.setChiusura(chiusura);
		dao.aggiornaCampo(campo);
		return SUCCESS;
	}

	// trasforma il testo del form in una data, oppure null se il campo è vuoto
	private LocalDate dataOppureNull(String testo) {
		if (testo == null || testo.isEmpty())
			return null;
		return LocalDate.parse(testo);
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public void setDal(String dal) {
		this.dal = dal;
	}

	public void setFino(String fino) {
		this.fino = fino;
	}

	public Campo getCampo() {
		return campo;
	}
}