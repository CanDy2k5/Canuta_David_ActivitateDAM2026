package com.example.myapplication;

import android.widget.BaseAdapter;
import android.content.Context;
import java.util.ArrayList;
import android.view.View;
import android.view.ViewGroup;
import android.view.LayoutInflater;
import android.widget.TextView;
public class CarteAdapter extends BaseAdapter{

    private ArrayList<Carte> listaCarti;
    private Context context;
    private int layoutId;

    public CarteAdapter(ArrayList<Carte> listaCarti, Context context, int layoutId) {
        this.listaCarti = listaCarti;
        this.context = context;
        this.layoutId = layoutId;
    }

    @Override
    public int getCount(){return listaCarti.size();}


    @Override
    public Object getItem(int position) {
        return listaCarti.get(position);
    }


    @Override
    public long getItemId(int position) {
        return position;
    }


    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(layoutId, parent, false);
        }

        Carte carte = listaCarti.get(position);

        TextView tvTitlu = convertView.findViewById(R.id.tvTitlu);
        TextView tvAutor = convertView.findViewById(R.id.tvAutor);
        TextView tvPagini = convertView.findViewById(R.id.tvNrPagini);
        TextView tvGen = convertView.findViewById(R.id.tvGen);
        TextView tvEvaluare = convertView.findViewById(R.id.tvEvaluare);
        TextView tvCitita = convertView.findViewById(R.id.tvCitita);
        TextView tvFormat = convertView.findViewById(R.id.tvFormat);
        TextView tvDisponibila = convertView.findViewById(R.id.tvDisponibila);


        tvTitlu.setText("Titlu: " + carte.getTitlu());
        tvAutor.setText("Autor: " + carte.getAutor());
        tvPagini.setText("Pagini: " + carte.getNumarPagini());
        tvGen.setText("Gen: " + carte.getGen());
        tvEvaluare.setText("Evaluare: " + carte.getEvaluare());
        tvCitita.setText("Citită: " + (carte.isCitita() ? "Da" : "Nu"));
        tvFormat.setText("Format: " + carte.getFormat());
        tvDisponibila.setText("Disponibilă: " + (carte.isDisponibila() ? "Da" : "Nu"));


        return convertView;
    }

}
