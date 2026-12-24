package it.unirc.pwm.circolofaraone.model;

import java.util.ArrayList;

public interface PartitaJSONDAO {
    ArrayList<Partita> getPartite(String jsonString);
}