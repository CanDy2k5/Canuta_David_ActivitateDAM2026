package com.example.seminar_8;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class ListaImaginiActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_imagini);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ArrayList<Imagine> listaImagini = new ArrayList<>();
        listaImagini.add(new Imagine(
                "https://thumb.wikimedia.org/wikipedia/commons/thumb/d/de/Colosseo_2020.jpg/330px-Colosseo_2020.jpg?utm_source=en.wikipedia.org&utm_campaign=api&utm_content=thumbnail",
                "Colosseumul, Roma", "https://en.wikipedia.org/wiki/Colosseum"));
        listaImagini.add(new Imagine(
                "https://thumb.wikimedia.org/wikipedia/commons/thumb/1/1d/Taj_Mahal_%28Edited%29.jpeg/330px-Taj_Mahal_%28Edited%29.jpeg?utm_source=en.wikipedia.org&utm_campaign=api&utm_content=thumbnail",
                "Taj Mahal, Agra", "https://en.wikipedia.org/wiki/Taj_Mahal"));
        listaImagini.add(new Imagine(
                "https://thumb.wikimedia.org/wikipedia/commons/thumb/e/e7/Great_Pyramid_of_Giza_-_Pyramid_of_Khufu.jpg/330px-Great_Pyramid_of_Giza_-_Pyramid_of_Khufu.jpg?utm_source=en.wikipedia.org&utm_campaign=api&utm_content=thumbnail",
                "Marea Piramidă din Giza", "https://en.wikipedia.org/wiki/Great_Pyramid_of_Giza"));
        listaImagini.add(new Imagine(
                "https://thumb.wikimedia.org/wikipedia/commons/thumb/8/89/Front_view_of_Statue_of_Liberty_%28cropped%29.jpg/330px-Front_view_of_Statue_of_Liberty_%28cropped%29.jpg?utm_source=en.wikipedia.org&utm_campaign=api&utm_content=thumbnail",
                "Statuia Libertății, New York", "https://en.wikipedia.org/wiki/Statue_of_Liberty"));
        listaImagini.add(new Imagine(
                "https://thumb.wikimedia.org/wikipedia/commons/thumb/0/05/Elizabeth_Tower_and_the_north_front_of_the_Palace_of_Westminster%2C_London.jpg/330px-Elizabeth_Tower_and_the_north_front_of_the_Palace_of_Westminster%2C_London.jpg?utm_source=en.wikipedia.org&utm_campaign=api&utm_content=thumbnail",
                "Big Ben, Londra", "https://en.wikipedia.org/wiki/Big_Ben"));

        ListView listViewImagini = findViewById(R.id.listViewImagini);
        ImageAdapter adapter = new ImageAdapter(this, listaImagini);
        listViewImagini.setAdapter(adapter);
        listViewImagini.setOnItemClickListener((parent, view, position, id) -> {
            Imagine imagine = adapter.getItem(position);
            if (imagine != null) {
                Intent intent = new Intent(this, DetaliiActivity.class);
                intent.putExtra(DetaliiActivity.EXTRA_URL_PAGINA, imagine.getUrlPagina());
                startActivity(intent);
            }
        });
    }
}
