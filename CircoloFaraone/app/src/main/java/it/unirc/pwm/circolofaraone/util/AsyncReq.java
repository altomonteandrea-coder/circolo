package it.unirc.pwm.circolofaraone.util;

import android.app.Activity;
import android.app.ProgressDialog;
import android.os.AsyncTask;

import it.unirc.pwm.circolofaraone.R;

public class AsyncReq extends AsyncTask<InternetConnection, Void, String> {

    private ProgressDialog progressDialog;
    private Activity activity;              // serve per mostrare il caricamento
    private RispostaServer destinatario;    // chi riceve il JSON

    public AsyncReq(Activity activity, RispostaServer destinatario) {
        this.activity = activity;
        this.destinatario = destinatario;
    }

    @Override
    protected void onPreExecute() {
        super.onPreExecute();
        progressDialog = ProgressDialog.show(activity,
                activity.getString(R.string.attendere),
                activity.getString(R.string.caricamento), true);
    }

    @Override
    protected String doInBackground(InternetConnection... params) {
        return params[0].getHttpSource();
    }

    @Override
    protected void onPostExecute(String jsonString) {
        super.onPostExecute(jsonString);
        if (progressDialog != null)
            progressDialog.dismiss();
        destinatario.setResult(jsonString);
    }
}