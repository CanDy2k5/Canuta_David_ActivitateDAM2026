 package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AdaugaCarte extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga_carte);

        // Initializarea componentelor
        EditText etTitlu = findViewById(R.id.etTitlu);
        EditText etAutor = findViewById(R.id.etAutor);
        EditText etPagini = findViewById(R.id.etPagini);

        CheckBox cbCitita = findViewById(R.id.cbCitita);
        RadioGroup rgFormat = findViewById(R.id.rgFormat);
        Spinner spGen = findViewById(R.id.spGenLit);
        RatingBar ratingCarte = findViewById(R.id.ratingCarte);
        Switch swDisponibila = findViewById(R.id.swDisponibila);

        Button btnSalveaza = findViewById(R.id.btnSalveaza);

        // Preluarea datelor primite de la activitatea anterioara
        Intent intentPrimit = getIntent();


        Carte cartePrimita;

        if (android.os.Build.VERSION.SDK_INT >= 33) {
            cartePrimita = intentPrimit.getParcelableExtra("carte", Carte.class);
        } else {
            cartePrimita = intentPrimit.getParcelableExtra("carte");
        }


        int pozitie = intentPrimit.getIntExtra("pozitie", -1);

        // Daca am primit o carte, completam formularul
        if (cartePrimita != null) {

            etTitlu.setText(cartePrimita.getTitlu());
            etAutor.setText(cartePrimita.getAutor());
            etPagini.setText(
                    String.valueOf(cartePrimita.getNumarPagini())
            );

            cbCitita.setChecked(cartePrimita.isCitita());
            ratingCarte.setRating(cartePrimita.getEvaluare());
            swDisponibila.setChecked(cartePrimita.isDisponibila());

            // Selectarea formatului
            if (cartePrimita.getFormat().equals("Fizic")) {
                rgFormat.check(R.id.rbFizic);
            } else if (cartePrimita.getFormat().equals("Digital")) {
                rgFormat.check(R.id.rbDigital);
            }

            // Selectarea genului in Spinner
            for (int i = 0; i < spGen.getCount(); i++) {
                if (spGen.getItemAtPosition(i).toString()
                        .equals(cartePrimita.getGen())) {

                    spGen.setSelection(i);
                    break;
                }
            }
        }

        // Salvarea cartii
        btnSalveaza.setOnClickListener(v -> {

            String titlu = etTitlu.getText().toString();
            String autor = etAutor.getText().toString();
            String paginiText = etPagini.getText().toString();

            // Validarea campurilor
            if (titlu.isEmpty() || autor.isEmpty()
                    || paginiText.isEmpty()) {

                Toast.makeText(
                        this,
                        "Completeaza toate campurile!",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            int numarPagini;

            try {
                numarPagini = Integer.parseInt(paginiText);
            } catch (NumberFormatException e) {
                etPagini.setError("Numar de pagini invalid");
                return;
            }

            // CheckBox
            boolean citita = cbCitita.isChecked();

            // RadioGroup
            int idSelectat = rgFormat.getCheckedRadioButtonId();

            String format = "Neselectat";

            if (idSelectat == R.id.rbFizic) {
                format = "Fizic";
            } else if (idSelectat == R.id.rbDigital) {
                format = "Digital";
            }

            // Spinner
            String gen = spGen.getSelectedItem().toString();

            // RatingBar
            float evaluare = ratingCarte.getRating();

            // Switch
            boolean disponibila = swDisponibila.isChecked();

            // Construirea cartii cu valorile formularului
            Carte carte = new Carte(
                    titlu,
                    autor,
                    numarPagini,
                    citita,
                    format,
                    gen,
                    evaluare,
                    disponibila
            );

            carte.afisare();

            // Pregatirea rezultatului
            Intent rezultat = new Intent();

            rezultat.putExtra("carte", carte);
            rezultat.putExtra("pozitie", pozitie);

            // Diferentiem adaugarea de editare
            if (cartePrimita != null) {
                Toast.makeText(
                        this,
                        "Cartea a fost modificata!",
                        Toast.LENGTH_SHORT
                ).show();
            } else {
                Toast.makeText(
                        this,
                        "Cartea a fost adaugata!",
                        Toast.LENGTH_SHORT
                ).show();
            }

            setResult(RESULT_OK, rezultat);
            finish();
        });

        // Gestionarea marginilor ecranului
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                }
        );
    }
}
