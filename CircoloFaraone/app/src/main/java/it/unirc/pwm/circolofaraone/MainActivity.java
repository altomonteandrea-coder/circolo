package it.unirc.pwm.circolofaraone;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

import it.unirc.pwm.circolofaraone.model.Partita;
import it.unirc.pwm.circolofaraone.model.PartitaJSONDAO;
import it.unirc.pwm.circolofaraone.model.PartitaJSONDAOImpl;
import it.unirc.pwm.circolofaraone.util.AsyncReq;
import it.unirc.pwm.circolofaraone.util.InternetConnection;
import it.unirc.pwm.circolofaraone.util.RispostaServer;

public class MainActivity extends AppCompatActivity implements RispostaServer {

    private static final String FILE_PARTITE = "partite.json";

    private ListView lista;

    // una volta sola: preparo la grafica
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        // evita che il contenuto finisca sotto le barre di sistema
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        // la Toolbar del layout fa da action bar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        setTitle(R.string.titolo_partite);

        lista = findViewById(R.id.lista);
        lista.setEmptyView(findViewById(R.id.vuoto));

        // listener: cosa fare quando si tocca una riga
        lista.setOnItemClickListener((parent, view, position, idRiga) -> {
            Partita scelta = (Partita) parent.getItemAtPosition(position);
            new AlertDialog.Builder(this)
                    .setTitle(R.string.partecipa_titolo)
                    .setMessage(getString(R.string.partecipa_domanda) + "\n\n" + scelta)
                    .setPositiveButton(R.string.si, (dialog, tasto) -> partecipa(scelta.getId()))
                    .setNegativeButton(R.string.no, null)
                    .show();
        });
    }

    // ogni volta che la schermata torna visibile: ricarico le partite
    @Override
    protected void onResume() {
        super.onResume();
        caricaPartite();
    }

    // mette le voci di menu_main.xml nella barra
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    // chiamato quando si tocca una voce del menù
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.aggiorna) {
            caricaPartite();
            return true;
        }
        if (id == R.id.mie_partite) {
            // intent ESPLICITO: dico io quale Activity aprire
            startActivity(new Intent(this, MiePartiteActivity.class));
            return true;
        }
        if (id == R.id.come_arrivare) {
            comeArrivare();
            return true;
        }
        if (id == R.id.esci) {
            esci();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // intent IMPLICITO: dico solo COSA voglio fare (vedere un luogo sulla mappa),
    // Android sceglie l'app adatta (di solito Google Maps)
    private void comeArrivare() {
        Uri luogo = Uri.parse("geo:0,0?q=" + Uri.encode(getString(R.string.indirizzo_circolo)));
        Intent intent = new Intent(Intent.ACTION_VIEW, luogo);
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            // sul telefono non c'è nessuna app che sa aprire una mappa
            Toast.makeText(this, R.string.nessuna_mappa, Toast.LENGTH_LONG).show();
        }
    }

    private void esci() {
        // cancello tutto quello che il login aveva salvato
        getSharedPreferences(LoginActivity.PREFS, MODE_PRIVATE).edit().clear().apply();
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }

    private void caricaPartite() {
        InternetConnection connessione =
                new InternetConnection(getString(R.string.url_server) + "partiteAperte");
        new AsyncReq(this, this).execute(connessione);
    }

    private void partecipa(int idPartita) {
        // l'id del giocatore l'ha salvato LoginActivity
        int idGiocatore = getSharedPreferences(LoginActivity.PREFS, MODE_PRIVATE)
                .getInt("id", 0);
        String url = getString(R.string.url_server) + "partecipa"
                + "?id=" + idPartita + "&idGiocatore=" + idGiocatore;
        new AsyncReq(this, this).execute(new InternetConnection(url));
    }

    // chiamato da AsyncReq: può arrivare la lista oppure l'esito di "partecipa"
    @Override
    public void setResult(String jsonString) {
        try {
            JSONObject risposta = new JSONObject(jsonString);
            if (risposta.has("messaggio")) {
                // esito di "partecipa"
                Toast.makeText(this, risposta.getString("messaggio"), Toast.LENGTH_LONG).show();
                if (risposta.getBoolean("ok"))
                    caricaPartite();   // ricarico: i posti liberi sono cambiati
                return;
            }
        } catch (JSONException e) {
            // il server non ha risposto: provo con l'ultima lista salvata
            String salvata = leggiDaFile();
            if (salvata != null) {
                mostraLista(salvata);
                Toast.makeText(this, R.string.server_dati_vecchi, Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, R.string.server_non_raggiungibile, Toast.LENGTH_LONG).show();
            }
            return;
        }

        // è arrivata la lista: la salvo e la mostro
        salvaSuFile(jsonString);
        mostraLista(jsonString);
    }

    private void mostraLista(String jsonString) {
        PartitaJSONDAO dao = new PartitaJSONDAOImpl();
        ArrayList<Partita> partite = dao.getPartite(jsonString);
        ArrayAdapter<Partita> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, partite);
        lista.setAdapter(adapter);
    }

    // scrive il JSON nella memoria interna dell'app
    private void salvaSuFile(String jsonString) {
        try (FileOutputStream out = openFileOutput(FILE_PARTITE, MODE_PRIVATE)) {
            out.write(jsonString.getBytes());
        } catch (IOException e) {
            // se non riesco a salvare, l'app funziona lo stesso
        }
    }

    // rilegge il JSON salvato; null se il file non c'è ancora
    private String leggiDaFile() {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(openFileInput(FILE_PARTITE)))) {
            StringBuilder testo = new StringBuilder();
            String riga;
            while ((riga = reader.readLine()) != null)
                testo.append(riga);
            return testo.toString();
        } catch (IOException e) {
            return null;
        }
    }
}