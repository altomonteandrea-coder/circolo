package it.unirc.pwm.circolofaraone.model;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class PartitaJSONDAOImpl implements PartitaJSONDAO {

    private static final String TAG = "PartitaJSON";

    @Override
    public ArrayList<Partita> getPartite(String jsonString) {
        ArrayList<Partita> lista = new ArrayList<>();
        try {
            JSONObject radice = new JSONObject(jsonString);
            JSONArray array = radice.getJSONArray(PartitaJSONContract.arrayName);

            for (int i = 0; i < array.length(); i++) {
                JSONObject o = array.getJSONObject(i);
                int id = o.getInt(PartitaJSONContract.PartitaObject.id);
                String data = o.getString(PartitaJSONContract.PartitaObject.data);
                String ora = o.getString(PartitaJSONContract.PartitaObject.ora);
                String campo = o.getString(PartitaJSONContract.PartitaObject.campo);
                String org = o.getString(PartitaJSONContract.PartitaObject.organizzatore);
                int posti = o.getInt(PartitaJSONContract.PartitaObject.postiLiberi);
                lista.add(new Partita(id, data, ora, campo, org, posti));
            }
        } catch (JSONException e) {
            Log.e(TAG, "JSON non valido: " + e.getMessage());
        }
        return lista;
    }
}