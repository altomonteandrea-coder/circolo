package it.unirc.pwm.circolofaraone.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

import android.util.Log;

// scarica il testo (il JSON) da un indirizzo del server
// presa dall'esempio 09connection del corso
public class InternetConnection {
    private static final String TAG = "InternetConnection";

    private URL url;

    public InternetConnection(String stringUrl) {
        try {
            this.url = new URL(stringUrl);
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
    }

    public String getHttpSource() {
        StringBuilder stringBuilder = new StringBuilder();
        InputStream is = null;
        try {
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setConnectTimeout(15000); // se il server non risponde in 15 secondi, rinuncia
            conn.connect();
            int responseCode = conn.getResponseCode();
            Log.d(TAG, "Risposta del server: " + responseCode);
            if (responseCode != 200) {
                Log.e(TAG, "Server non raggiungibile");
                return "";
            }
            is = conn.getInputStream();
            BufferedReader r = new BufferedReader(new InputStreamReader(is));
            String line;
            while ((line = r.readLine()) != null) {
                stringBuilder.append(line);
            }
        } catch (IOException e) {
            Log.e(TAG, e.toString());
        } finally {
            if (is != null)
                try {
                    is.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
        }
        Log.d(TAG, stringBuilder.toString());
        return stringBuilder.toString();
    }
}