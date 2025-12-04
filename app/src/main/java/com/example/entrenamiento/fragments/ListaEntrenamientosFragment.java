package com.example.entrenamiento.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.fragment.app.Fragment;

import com.example.entrenamiento.R;
import com.example.entrenamiento.adapter.EntrenamientoAdapter;
import com.example.entrenamiento.model.Entrenamiento;
import com.example.entrenamiento.utils.DataManager;

import java.util.List;

public class ListaEntrenamientosFragment extends Fragment {

    private ListView listView;
    private EntrenamientoAdapter adapter;
    private List<Entrenamiento> entrenamientos;
    private OnEntrenamientoSelectedListener listener;

    // INTERFAZ CON EL TIPO COMPLETO
    public interface OnEntrenamientoSelectedListener {
        void onEntrenamientoSelected(com.example.entrenamiento.model.Entrenamiento entrenamiento);
    }

    public void setOnEntrenamientoSelectedListener(OnEntrenamientoSelectedListener listener) {
        this.listener = listener;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_lista_entrenamiento, container, false);

        listView = view.findViewById(R.id.listViewEntrenamientos);
        entrenamientos = DataManager.getInstance().getEntrenamientos();

        adapter = new EntrenamientoAdapter(getContext(), entrenamientos);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (listener != null) {
                    listener.onEntrenamientoSelected(entrenamientos.get(position));
                }
            }
        });

        return view;
    }

    public void actualizarLista() {
        if (adapter != null) {
            entrenamientos = DataManager.getInstance().getEntrenamientos();
            adapter.clear();
            adapter.addAll(entrenamientos);
            adapter.notifyDataSetChanged();
        }
    }
}