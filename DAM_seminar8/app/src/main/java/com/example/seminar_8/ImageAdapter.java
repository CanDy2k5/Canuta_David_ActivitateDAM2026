package com.example.seminar_8;

import android.content.Context;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.view.View;
import android.view.ViewGroup;
import android.view.LayoutInflater;
import androidx.annotation.Nullable;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;

import java.util.ArrayList;

public class ImageAdapter extends ArrayAdapter<Imagine> {

    public ImageAdapter(Context context, ArrayList<Imagine> listaImagini){
        super(context, 0, listaImagini);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView,
                        @NonNull ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.custom_layout, parent, false);
        }

        ImageView imageView = convertView.findViewById(R.id.imageView);
        TextView textView = convertView.findViewById(R.id.textViewDescriere);

        Imagine imagine = getItem(position);
        if (imagine != null) {
            textView.setText(imagine.getDescriere());
            imageView.setContentDescription(imagine.getDescriere());

            Glide.with(convertView)
                    .load(imagine.getUrlImagine())
                    .placeholder(android.R.drawable.ic_menu_gallery)
                    .error(android.R.drawable.ic_menu_report_image)
                    .into(imageView);
        }

        return convertView;
    }
}
