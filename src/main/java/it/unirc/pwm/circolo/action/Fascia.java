package it.unirc.pwm.circolo.action;

import java.util.ArrayList;
import java.util.List;

public class Fascia {

	private String ora; // es. "17:30"
	private List<String> stati = new ArrayList<>(); // "libero" o "occupato", uno per campo

	public Fascia(String ora) {
		this.ora = ora;
	}

	public String getOra() {
		return ora;
	}

	public List<String> getStati() {
		return stati;
	}
}