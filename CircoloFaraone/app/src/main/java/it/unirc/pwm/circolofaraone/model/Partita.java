package it.unirc.pwm.circolofaraone.model;

public class Partita {

    private int id;
    private String data;
    private String ora;
    private String campo;
    private String organizzatore;
    private int postiLiberi;

    public Partita(int id, String data, String ora, String campo,
                   String organizzatore, int postiLiberi) {
        this.id = id;
        this.data = data;
        this.ora = ora;
        this.campo = campo;
        this.organizzatore = organizzatore;
        this.postiLiberi = postiLiberi;
    }

    public int getId() {
        return id;
    }

    // è il testo che la lista mostrerà per ogni riga
    @Override
    public String toString() {
        return data + " ore " + ora + " - " + campo
                + "\nOrganizza: " + organizzatore
                + " - posti liberi: " + postiLiberi;
    }
}