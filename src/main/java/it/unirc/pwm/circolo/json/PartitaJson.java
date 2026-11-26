package it.unirc.pwm.circolo.json;

import it.unirc.pwm.circolo.model.Prenotazione;

// DTO: un oggetto semplice con solo i dati che servono all'app Android,
// tutti come testo o numeri (niente password, niente riferimenti circolari)
public class PartitaJson {

	private int id;
	private String data;
	private String ora;
	private String campo;
	private String organizzatore;
	private int postiLiberi;

	// copio dalla prenotazione solo quello che serve
	public PartitaJson(Prenotazione p) {
		id = p.getId();
		data = p.getDataItaliana();
		ora = p.getOraInizio().toString();
		campo = p.getCampo().getNome();
		organizzatore = p.intestatario();
		postiLiberi = p.getPostiLiberi();
	}

	public int getId() {
		return id;
	}

	public String getData() {
		return data;
	}

	public String getOra() {
		return ora;
	}

	public String getCampo() {
		return campo;
	}

	public String getOrganizzatore() {
		return organizzatore;
	}

	public int getPostiLiberi() {
		return postiLiberi;
	}
}