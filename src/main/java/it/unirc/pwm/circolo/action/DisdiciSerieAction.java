package it.unirc.pwm.circolo.action;

import java.util.Map;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.circolo.dao.SerieDAO;
import it.unirc.pwm.circolo.dao.SerieDAOHibernateImpl;
import it.unirc.pwm.circolo.model.Giocatore;
import it.unirc.pwm.circolo.model.Prenotazione;
import it.unirc.pwm.circolo.model.Serie;

public class DisdiciSerieAction extends ActionSupport {

	private int id; // la serie da disdire, arriva dal link

	@Override
	public String execute() {
		Map<String, Object> sessione = ActionContext.getContext().getSession();
		boolean admin = sessione.get("admin") != null;
		Giocatore giocatore = (Giocatore) sessione.get("giocatore");
		if (!admin && giocatore == null)
			return LOGIN;

		// dove torno alla fine: il gestore alla sua pagina, il giocatore alla sua
		String ritorno = admin ? "admin" : SUCCESS;

		SerieDAO dao = new SerieDAOHibernateImpl();
		Serie s = dao.getSerie(id);
		if (s == null)
			return ritorno;

		// il giocatore può disdire solo una serie sua; il gestore qualsiasi serie
		if (!admin) {
			for (Prenotazione p : s.getPrenotazioni()) {
				if (p.getOrganizzatore() == null || p.getOrganizzatore().getId() != giocatore.getId())
					return ritorno; // non è sua: non faccio niente
			}
		}

		dao.eliminaSerie(id); // il cascade cancella anche tutte le prenotazioni
		return ritorno;
	}

	public void setId(int id) {
		this.id = id;
	}
}