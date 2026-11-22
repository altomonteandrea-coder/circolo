package it.unirc.pwm.circolo.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Set;
import java.util.HashSet;

public class Prenotazione {

	private int id;
	private LocalDate data;
	private LocalTime oraInizio;
	private int durata; // 60 o 90 minuti
	private double prezzo; // il prezzo al momento della prenotazione
	private Campo campo; // il campo prenotato (padel o tennis)
	private Giocatore organizzatore; // vuoto se la prenotazione è per un ospite
	private String nomeOspite; // solo se prenota il gestore per un non registrato
	private String telefonoOspite;
	private int postiLiberi = 0;
	private Set<Giocatore> partecipanti = new HashSet<>();

	public Prenotazione() {
	}

	// a chi è intestata: il giocatore registrato oppure l'ospite
	public String intestatario() {
		if (organizzatore != null)
			return organizzatore.getNome() + " " + organizzatore.getCognome();
		return nomeOspite + " (ospite)";
	}

	// la prenotazione è in conflitto se il campo è chiuso nel suo giorno
	public boolean inConflitto() {
		return !campo.apertoIl(data);
	}

	// il telefono da chiamare: quello del giocatore registrato oppure quello
	// dell'ospite
	public String telefonoContatto() {
		if (organizzatore != null)
			return organizzatore.getTelefono();
		return telefonoOspite;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public LocalDate getData() {
		return data;
	}

	public void setData(LocalDate data) {
		this.data = data;
	}

	public LocalTime getOraInizio() {
		return oraInizio;
	}

	public void setOraInizio(LocalTime oraInizio) {
		this.oraInizio = oraInizio;
	}

	public int getDurata() {
		return durata;
	}

	public void setDurata(int durata) {
		this.durata = durata;
	}

	public double getPrezzo() {
		return prezzo;
	}

	public void setPrezzo(double prezzo) {
		this.prezzo = prezzo;
	}

	public Campo getCampo() {
		return campo;
	}

	public void setCampo(Campo campo) {
		this.campo = campo;
	}

	public Giocatore getOrganizzatore() {
		return organizzatore;
	}

	public void setOrganizzatore(Giocatore organizzatore) {
		this.organizzatore = organizzatore;
	}

	public String getNomeOspite() {
		return nomeOspite;
	}

	public void setNomeOspite(String nomeOspite) {
		this.nomeOspite = nomeOspite;
	}

	public String getTelefonoOspite() {
		return telefonoOspite;
	}

	public void setTelefonoOspite(String telefonoOspite) {
		this.telefonoOspite = telefonoOspite;
	}

	public int getPostiLiberi() {
		return postiLiberi;
	}

	public void setPostiLiberi(int postiLiberi) {
		this.postiLiberi = postiLiberi;
	}

	public Set<Giocatore> getPartecipanti() {
		return partecipanti;
	}

	public void setPartecipanti(Set<Giocatore> partecipanti) {
		this.partecipanti = partecipanti;
	}
}