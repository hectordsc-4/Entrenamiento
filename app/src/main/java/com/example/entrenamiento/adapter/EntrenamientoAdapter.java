package com.example.entrenamiento.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.entrenamiento.model.Entrenamiento;
import com.example.entrenamiento.R;
import java.util.List;

public class EntrenamientoAdapter extends ArrayAdapter<Entrenamiento> {

    public EntrenamientoAdapter(Context context, List<Entrenamiento> entrenamientos) {
        super(context, 0, entrenamientos);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_entrenamiento, parent, false);
        }

        Entrenamiento entrenamiento = getItem(position);

        ImageView imagen = convertView.findViewById(R.id.imagenEntrenamiento);
        TextView nombre = convertView.findViewById(R.id.nombreEntrenamiento);
        TextView descripcion = convertView.findViewById(R.id.descripcionEntrenamiento);

        if (entrenamiento != null) {
            imagen.setImageResource(entrenamiento.getImagenId());
            nombre.setText(entrenamiento.getNombre());
            descripcion.setText(entrenamiento.getDescripcion());
        }

        return convertView;
    }
}