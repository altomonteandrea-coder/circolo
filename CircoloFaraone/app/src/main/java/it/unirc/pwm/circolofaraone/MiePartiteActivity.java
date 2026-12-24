package it.unirc.pwm.circolofaraone;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

import it.unirc.pwm.circolofaraone.model.Partita;
import it.unirc.pwm.circolofaraone.model.PartitaJSONDAO;
import it.unirc.pwm.circolofaraone.model.PartitaJSONDAOImpl;
import it.unirc.pwm.circolofaraone.util.AsyncReq;
import it.unirc.pwm.circolofaraone.util.InternetConnection;
import it.unirc.pwm.circolofaraone.util.RispostaServer;

public class MiePartiteActivity extends AppCompatActivity implements RispostaServer {

    private ListView lista;

    // una volta sola: preparo la grafica
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mie_partite);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        setTitle("Le mie partite");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);   // freccia indietro

        lista = findViewById(R.id.lista);
        lista.setEmptyView(findViewById(R.id.vuoto));
    }

    // ogni volta che la schermata torna visibile: ricarico i dati
    @Override
    protected void onResume() {
        super.onResume();
        int idGiocatore = getSharedPreferences(LoginActivity.PREFS, MODE_PRIVATE)
                .getInt("id", 0);
        String url = getString(R.string.url_server) + "miePartite?idGiocatore=" + idGiocatore;
        new AsyncReq(this, this).execute(new InternetConnection(url));
    }

    // freccia indietro nella barra: chiudo questa schermata
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    @Override
    public void setResult(String jsonString) {
        if (jsonString == null || jsonString.isEmpty()) {
            Toast.makeText(this, "Server non raggiungibile", Toast.LENGTH_LONG).show();
            return;
        }
        PartitaJSONDAO dao = new PartitaJSONDAOImpl();
        ArrayList<Partita> partite = dao.getPartite(jsonString);
        ArrayAdapter<Partita> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, partite);
        lista.setAdapter(adapter);
    }
}