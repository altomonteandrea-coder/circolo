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
	private String fino; // dal form, es. "2026-11-30"; può restare vuota
	private Campo campo; // serve alla JSP per mostrare il nome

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
		if (fino == null || fino.isEmpty())
			campo.setChiusoFino(null);
		else
			campo.setChiusoFino(LocalDate.parse(fino));
		dao.aggiornaCampo(campo);
		return SUCCESS;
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

	public void setFino(String fino) {
		this.fino = fino;
	}

	public Campo getCampo() {
		return campo;
	}
}