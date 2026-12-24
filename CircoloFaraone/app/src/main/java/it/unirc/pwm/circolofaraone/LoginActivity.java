package it.unirc.pwm.circolofaraone;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONException;
import org.json.JSONObject;

import it.unirc.pwm.circolofaraone.util.AsyncReq;
import it.unirc.pwm.circolofaraone.util.InternetConnection;
import it.unirc.pwm.circolofaraone.util.RispostaServer;

public class LoginActivity extends AppCompatActivity implements RispostaServer {

    public static final String PREFS = "circolo";

    private EditText email;
    private EditText password;
    private CheckBox ricordami;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left + 32, bars.top + 32, bars.right + 32, bars.bottom + 32);
            return insets;
        });

        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        ricordami = findViewById(R.id.ricordami);

        // se l'utente aveva scelto "Ricordami", entra da solo
        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        String emailSalvata = prefs.getString("email", null);
        String passwordSalvata = prefs.getString("password", null);
        if (emailSalvata != null && passwordSalvata != null) {
            email.setText(emailSalvata);
            password.setText(passwordSalvata);
            ricordami.setChecked(true);
            login();
        }
    }

    // chiamato dal bottone (android:onClick="accedi")
    public void accedi(View view) {
        login();
    }

    private void login() {
        // Uri.encode protegge da caratteri speciali come & o spazi
        String url = getString(R.string.url_server) + "login"
                + "?email=" + Uri.encode(email.getText().toString())
                + "&password=" + Uri.encode(password.getText().toString());
        new AsyncReq(this, this).execute(new InternetConnection(url));
    }

    @Override
    public void setResult(String jsonString) {
        try {
            JSONObject risposta = new JSONObject(jsonString);
            if (!risposta.getBoolean("ok")) {
                Toast.makeText(this, "Email o password errati", Toast.LENGTH_LONG).show();
                return;
            }

            SharedPreferences.Editor editor =
                    getSharedPreferences(PREFS, MODE_PRIVATE).edit();
            if (ricordami.isChecked()) {
                editor.putString("email", email.getText().toString());
                editor.putString("password", password.getText().toString());
            } else {
                editor.remove("email");
                editor.remove("password");
            }
            editor.putInt("id", risposta.getInt("id"));
            editor.putString("nome", risposta.getString("nome"));
            editor.apply();

            startActivity(new Intent(this, MainActivity.class));
            finish();   // chiude il login: con "indietro" non ci si torna
        } catch (JSONException e) {
            // risposta vuota o non valida: il server non è raggiungibile
            Toast.makeText(this, "Server non raggiungibile", Toast.LENGTH_LONG).show();
        }
    }
}