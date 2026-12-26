package it.unirc.pwm.circolo.action;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.ModelDriven;

import it.unirc.pwm.circolo.dao.GiocatoreDAOFactory;
import it.unirc.pwm.circolo.dao.PersonaDAOFactory;
import it.unirc.pwm.circolo.model.Giocatore;

// ModelDriven: Struts mette i valori del form (nome, cognome, email, password, telefono)
// direttamente nell'oggetto Giocatore restituito da getModel(), senza un attributo
// e un setter per ogni campo nell'action.
// I controlli sui campi li fa RegistrazioneAction-validation.xml, prima di execute.
public class RegistrazioneAction extends ActionSupport implements ModelDriven<Giocatore> {

	private Giocatore giocatore;

	public RegistrazioneAction() {
		giocatore = new Giocatore();
	}

	@Override
	public Giocatore getModel() {
		return giocatore;
	}

	@Override
	public String execute() {
		// 1. email già usata da un giocatore o dall'admin: serve il database
		if (PersonaDAOFactory.getDAO().getPersonaByEmail(giocatore.getEmail()) != null) {
			addActionError(getText("errore.emailUsata"));
			return INPUT;
		}

		// 2. il giocatore è già compilato da Struts: completo e salvo
		giocatore.setAttivo(true);
		GiocatoreDAOFactory.getDAO().salvaGiocatore(giocatore);

		// 3. lo considero già entrato
		ActionContext.getContext().getSession().put("giocatore", giocatore);
		return SUCCESS;
	}
}
