
package com.example.myapplication;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.IntentCompat;
import androidx.core.graphics.Insets;
import androidx.core.os.BundleCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Carte> listaCarti = new ArrayList<>();

    private ActivityResultLauncher<Intent> launcher;
    private ActivityResultLauncher<Intent> launcherListaCarti;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        TextView tvCarte = findViewById(R.id.tvCarte);

        // Restaurarea listei daca activitatea a fost recreata
        if (savedInstanceState != null) {
            ArrayList<Carte> listaSalvata =
                    BundleCompat.getParcelableArrayList(
                            savedInstanceState,
                            "listaCarti",
                            Carte.class
                    );

            if (listaSalvata != null) {
                listaCarti.clear();
                listaCarti.addAll(listaSalvata);
            }
        }

        // Primirea obiectului Carte din AdaugaCarte
        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK
                            && result.getData() != null) {

                        Carte carte = IntentCompat.getParcelableExtra(
                                result.getData(),
                                "carte",
                                Carte.class
                        );

                        if (carte != null) {
                            listaCarti.add(carte);
                            tvCarte.setText(carte.toString());
                        }
                    }
                }
        );

        // Primirea listei actualizate din ListaCarti
        launcherListaCarti = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK
                            && result.getData() != null) {

                        ArrayList<Carte> listaActualizata =
                                IntentCompat.getParcelableArrayListExtra(
                                        result.getData(),
                                        "listaCarti",
                                        Carte.class
                                );

                        if (listaActualizata != null) {
                            listaCarti.clear();
                            listaCarti.addAll(listaActualizata);
                        }
                    }
                }
        );

        // Buton pentru adaugarea unei carti
        Button btnAdaugaCarte = findViewById(R.id.buttonAdd);

        btnAdaugaCarte.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    AdaugaCarte.class
            );

            launcher.launch(intent);
        });

        // Buton pentru afisarea listei de carti
        Button btnListaCarti = findViewById(R.id.btnListaCarti);

        btnListaCarti.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    ListaCarti.class
            );

            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("listaCarti", listaCarti);
            intent.putExtras(bundle);

            launcherListaCarti.launch(intent);
        });

        // Ajustarea interfetei pentru marginile sistemului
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

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putParcelableArrayList("listaCarti", listaCarti);
        super.onSaveInstanceState(outState);
    }
}
