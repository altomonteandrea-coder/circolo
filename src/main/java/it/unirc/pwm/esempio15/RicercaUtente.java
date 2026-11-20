package it.unirc.pwm.esempio15;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts2.ActionSupport;

public class RicercaUtente extends ActionSupport{

	private static final long serialVersionUID = 1L;

	private static List<User> utenti;
	static {
		utenti=new ArrayList<User>();
		utenti.add(new User(1,"Mario","Rossi"));
		utenti.add(new User(2,"Franco","Bianchi"));
		utenti.add(new User(3,"Peppe","Verdi"));
		utenti.add(new User(4,"Ugo","Neri"));
		utenti.add(new User(5,"Enzo","Scuro"));
		utenti.add(new User(6,"Enza","Rosa"));
	}

	private int id;

	private ArrayList<User> result;


	public String execute()  {
		result=new ArrayList<User>();
		for(User u:utenti){
			if (u.getId()==id||(id==0))
				result.add(u);
		}
		return "SUCCESS";
	}

	public static List<User> getUtenti() {
		return utenti;
	}

	public static void setUtenti(List<User> utenti) {
		RicercaUtente.utenti = utenti;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public ArrayList<User> getResult() {
		return result;
	}

	public void setResult(ArrayList<User> result) {
		this.result = result;
	}
}
