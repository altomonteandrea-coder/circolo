package it.unirc.pwm.circolo.action;

import java.time.LocalDate;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.CampoDAO;
import it.unirc.pwm.circolo.dao.CampoDAOHibernateImpl;
import it.unirc.pwm.circolo.model.Campo;

public class AdminChiudiCampoAction extends ActionSupport {

	private int id;
	private String motivo;
	private String dal; // NUOVO: es. "2026-12-01"; può restare vuota (= da subito)
	private String fino; // es. "2026-12-05"; può restare vuota (= finché non si riapre)
	private Campo campo;

	// 1. mostra il form
	public String form() {
		if (ActionContext.getContext().getSession().get("admin") == null)
			return LOGIN;
		campo = new CampoDAOHibernateImpl().getCampo(id);
		return INPUT;
	}

	// 2. chiude il campo
	@Override
	public String execute() {
		if (ActionContext.getContext().getSession().get("admin") == null)
			return LOGIN;

		CampoDAO dao = new CampoDAOHibernateImpl();
		campo = dao.getCampo(id);
		campo.setAttivo(false);
		campo.setMotivoChiusura(motivo);
		campo.setChiusoDal(dataOppureNull(dal));
		campo.setChiusoFino(dataOppureNull(fino));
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