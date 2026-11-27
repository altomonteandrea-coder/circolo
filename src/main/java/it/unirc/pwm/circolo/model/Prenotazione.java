package it.unirc.pwm.circolo.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Set;

public class Prenotazione {

	private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	public static final int ORE_PREAVVISO = 1; // il giocatore può disdire o modificare fino a 1 ora prima

	private int id;
	private LocalDate data;
	private LocalTime oraInizio;
	private int durata; // 60 o 90 minuti
	private double prezzo; // il prezzo al momento della prenotazione
	private Campo campo; // il campo prenotato (padel o tennis)
	private Giocatore organizzatore; // vuoto se la prenotazione è per un ospite
	private String nomeOspite; // solo se prenota il gestore per un non registrato
	private String telefonoOspite;
	private int postiLiberi = 0; // > 0 se è una partita aperta
	private Set<Giocatore> partecipanti = new HashSet<>(); // chi si è unito alla partita aperta
	private String ospitiPartita; // nomi degli ospiti aggiunti, es. "Mario, Luca"
	private Serie serie; // vuota per le prenotazioni normali
	private Risultato risultato; // vuoto finché la partita non ha un risultato

	public Prenotazione() {
	}

	// ---------- logica ----------

	// a chi è intestata: il giocatore registrato oppure l'ospite
	public String intestatario() {
		if (organizzatore != null)
			return organizzatore.getNome() + " " + organizzatore.getCognome();
		return nomeOspite + " (ospite)";
	}

	// il telefono da chiamare: quello del giocatore registrato oppure quello
	// dell'ospite
	public String telefonoContatto() {
		if (organizzatore != null)
			return organizzatore.getTelefono();
		return telefonoOspite;
	}

	// la prenotazione è in conflitto se il campo è chiuso nel suo giorno
	public boolean inConflitto() {
		return !campo.apertoIl(data);
	}

	// la partita è già cominciata? (risultato e partite aperte)
	public boolean giaIniziata() {
		return LocalDateTime.of(data, oraInizio).isBefore(LocalDateTime.now());
	}

	// il giocatore può ancora disdire o modificare? (il gestore può sempre)
	public boolean disdicibile() {
		return LocalDateTime.now().isBefore(LocalDateTime.of(data, oraInizio).minusHours(ORE_PREAVVISO));
	}

	// nessun partecipante, nessun ospite e non cerca giocatori (per la cella
	// "Giocatori")
	public boolean senzaGiocatori() {
		return partecipanti.isEmpty() && ospitiPartita == null && postiLiberi == 0;
	}

	// quanti giocatori registrati si sono uniti (per l'avviso quando
	// l'organizzatore disdice)
	public int numeroIscritti() {
		return partecipanti.size();
	}

	// la data come la leggono gli italiani: 12/12/2026
	public String getDataItaliana() {
		return data.format(FORMATO_DATA);
	}

	// ---------- getter e setter ----------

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

	public String getOspitiPartita() {
		return ospitiPartita;
	}

	public void setOspitiPartita(String ospitiPartita) {
		this.ospitiPartita = ospitiPartita;
	}

	public Serie getSerie() {
		return serie;
	}

	public void setSerie(Serie serie) {
		this.serie = serie;
	}

	public Risultato getRisultato() {
		return risultato;
	}

	public void setRisultato(Risultato risultato) {
		this.risultato = risultato;
	}
}