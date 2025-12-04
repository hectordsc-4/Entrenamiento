package com.example.entrenamiento.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.example.entrenamiento.R;
import com.example.entrenamiento.model.Entrenamiento;

public class DetalleEntrenamientoFragment extends Fragment {

    private static final String ARG_ENTRENAMIENTO = "entrenamiento";
    private Entrenamiento entrenamiento;

    public static DetalleEntrenamientoFragment newInstance(Entrenamiento entrenamiento) {
        DetalleEntrenamientoFragment fragment = new DetalleEntrenamientoFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_ENTRENAMIENTO, entrenamiento);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            entrenamiento = (Entrenamiento) getArguments().getSerializable(ARG_ENTRENAMIENTO);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_detalle_entrenamiento, container, false);

        if (entrenamiento != null) {
            ImageView imagenGrande = view.findViewById(R.id.imagenGrande);
            TextView nombre = view.findViewById(R.id.nombreDetalle);
            TextView descripcion = view.findViewById(R.id.descripcionDetalle);
            TextView detalles = view.findViewById(R.id.detallesCompletos);

            imagenGrande.setImageResource(entrenamiento.getImagenId());
            nombre.setText(entrenamiento.getNombre());
            descripcion.setText(entrenamiento.getDescripcion());
            detalles.setText(entrenamiento.getDetalles());
        }

        return view;
    }
}