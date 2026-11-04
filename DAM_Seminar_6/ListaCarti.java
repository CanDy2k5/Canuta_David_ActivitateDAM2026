
package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import android.widget.ListView;
import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

public class ListaCarti extends AppCompatActivity {

    private ActivityResultLauncher<Intent> launcherEditare;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_carti);

        ListView listViewCarti = findViewById(R.id.listViewCarti);


        ArrayList<Carte> listaPrimita;

        if (android.os.Build.VERSION.SDK_INT >= 33) {
            listaPrimita = getIntent().getParcelableArrayListExtra(
                    "listaCarti", Carte.class);
        } else {
            listaPrimita = getIntent().getParcelableArrayListExtra("listaCarti");
        }


        final ArrayList<Carte> listaCarti =
                listaPrimita != null ? listaPrimita : new ArrayList<>();


        CarteAdapter adapter = new CarteAdapter(
                listaCarti,
                this,
                R.layout.custom_layout
        );

        listViewCarti.setAdapter(adapter);



        listViewCarti.setOnItemLongClickListener((parent, view, position, id) -> {
            listaCarti.remove(position);
            adapter.notifyDataSetChanged();

            Intent intent = new Intent();
            intent.putParcelableArrayListExtra("listaCarti", listaCarti);
            setResult(RESULT_OK, intent);

            Toast.makeText(this, "Cartea a fost stearsa!", Toast.LENGTH_SHORT).show();

            return true;
        });



        listViewCarti.setOnItemClickListener((parent, view, position, id) -> {
            Carte carteSelectata = listaCarti.get(position);

            Intent intent = new Intent(ListaCarti.this, AdaugaCarte.class);
            intent.putExtra("carte", carteSelectata);
            intent.putExtra("pozitie", position);

            launcherEditare.launch(intent);
        });



        launcherEditare = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK
                            && result.getData() != null) {

                        Intent data = result.getData();


                        Carte carteModificata;

                        if (android.os.Build.VERSION.SDK_INT >= 33) {
                            carteModificata = data.getParcelableExtra(
                                    "carte", Carte.class);
                        } else {
                            carteModificata = data.getParcelableExtra("carte");
                        }


                        int pozitie = data.getIntExtra("pozitie", -1);

                        if (carteModificata != null
                                && pozitie >= 0
                                && pozitie < listaCarti.size()) {

                            listaCarti.set(pozitie, carteModificata);
                            adapter.notifyDataSetChanged();
                        }
                    }
                }
        );




    }
}
