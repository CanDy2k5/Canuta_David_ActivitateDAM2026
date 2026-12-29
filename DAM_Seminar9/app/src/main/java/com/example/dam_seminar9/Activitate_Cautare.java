package com.example.dam_seminar9;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Activitate_Cautare extends AppCompatActivity {

    private static final String API_KEY = BuildConfig.ACCUWEATHER_API_KEY;

    private EditText etOras;
    private Button btnCallAPI;
    private TextView tvCodOras;

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activitate_cautare);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etOras = findViewById(R.id.etOras);
        btnCallAPI = findViewById(R.id.btnCallAPI);
        tvCodOras = findViewById(R.id.tvCodOras);

        Spinner spZile = findViewById(R.id.spZile);
        ArrayAdapter<String> adaptor = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, new String[]{"1 zi", "5 zile"});
        adaptor.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spZile.setAdapter(adaptor);

        btnCallAPI.setOnClickListener(v -> {
            String oras = etOras.getText().toString().trim();

            if (oras.isEmpty()) {
                etOras.setError("Introduceti numele unui oras");
                return;
            }

            if (API_KEY.isEmpty()) {
                tvCodOras.setText("Adaugati ACCUWEATHER_API_KEY in local.properties.");
                return;
            }

            String perioada = spZile.getSelectedItemPosition() == 0 ? "1day" : "5day";
            spZile.setEnabled(false);
            tvCodOras.setText("Se cauta...");
            btnCallAPI.setEnabled(false);

            executor.execute(() -> {
                try {
                    String codOras = cautaCodOras(oras);
                    String rezultat;

                    if (codOras == null) {
                        rezultat = "Nu a fost gasit niciun oras.";
                    } else {
                        String temperaturi = obtineTemperaturi(codOras, perioada);
                        rezultat = "Codul orasului: " + codOras + "\n" + temperaturi;
                    }

                    handler.post(() -> {
                        if (isFinishing() || isDestroyed()) {
                            return;
                        }
                        spZile.setEnabled(true);
                        btnCallAPI.setEnabled(true);
                        tvCodOras.setText(rezultat);
                    });
                } catch (Exception e) {
                    String mesajEroare = e.getMessage();
                    handler.post(() -> {
                        if (isFinishing() || isDestroyed()) {
                            return;
                        }
                        spZile.setEnabled(true);
                        btnCallAPI.setEnabled(true);
                        tvCodOras.setText("Eroare: " + mesajEroare);
                    });
                }
            });
        });
    }

    private String cautaCodOras(String oras) throws Exception {
        String orasCodificat = URLEncoder.encode(oras, "UTF-8");
        String adresa = "https://dataservice.accuweather.com"
                + "/locations/v1/cities/search?q=" + orasCodificat;
        JSONArray orase = new JSONArray(citesteRaspuns(adresa));

        if (orase.length() == 0) {
            return null;
        }

        JSONObject primulOras = orase.getJSONObject(0);
        return primulOras.getString("Key");
    }

    private String obtineTemperaturi(String codOras, String perioada) throws Exception {
        String codCodificat = URLEncoder.encode(codOras, "UTF-8");
        String adresa = "https://dataservice.accuweather.com"
                + "/forecasts/v1/daily/" + perioada + "/" + codCodificat + "?metric=true";

        JSONObject raspuns = new JSONObject(citesteRaspuns(adresa));
        JSONArray prognoze = raspuns.getJSONArray("DailyForecasts");
        if (prognoze.length() == 0) {
            throw new Exception("Nu exista prognoza pentru acest oras.");
        }

        StringBuilder rezultat = new StringBuilder();
        for (int i = 0; i < prognoze.length(); i++) {
            JSONObject prognoza = prognoze.getJSONObject(i);
            String data = prognoza.getString("Date").split("T")[0];
            JSONObject temperaturi = prognoza.getJSONObject("Temperature");
            JSONObject minima = temperaturi.getJSONObject("Minimum");
            JSONObject maxima = temperaturi.getJSONObject("Maximum");

            if (i > 0) {
                rezultat.append("\n\n");
            }
            rezultat.append(data)
                    .append("\nTemperatura minima: ").append(minima.getDouble("Value"))
                    .append(" \u00B0").append(minima.getString("Unit"))
                    .append("\nTemperatura maxima: ").append(maxima.getDouble("Value"))
                    .append(" \u00B0").append(maxima.getString("Unit"));
        }
        return rezultat.toString();
    }

    private String citesteRaspuns(String adresa) throws Exception {
        HttpURLConnection conexiune = null;
        try {
            URL url = new URL(adresa);
            conexiune = (HttpURLConnection) url.openConnection();
            conexiune.setRequestMethod("GET");
            conexiune.setRequestProperty("Authorization", "Bearer " + API_KEY);
            conexiune.setRequestProperty("Accept", "application/json");
            conexiune.setConnectTimeout(10000);
            conexiune.setReadTimeout(10000);

            int codRaspuns = conexiune.getResponseCode();
            if (codRaspuns != HttpURLConnection.HTTP_OK) {
                throw new Exception("Eroare HTTP: " + codRaspuns);
            }

            StringBuilder raspuns = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conexiune.getInputStream(), "UTF-8"))) {
                String linie;
                while ((linie = reader.readLine()) != null) {
                    raspuns.append(linie);
                }
            }
            return raspuns.toString();
        } finally {
            if (conexiune != null) {
                conexiune.disconnect();
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
