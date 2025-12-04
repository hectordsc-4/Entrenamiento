package com.example.entrenamiento.fragments;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.example.entrenamiento.R;
import com.example.entrenamiento.model.Entrenamiento;
import com.example.entrenamiento.utils.DataManager;

public class NuevoEntrenamientoDialogFragment extends DialogFragment {

    private EditText editNombre;
    private EditText editDescripcion;
    private EditText editDetalles;
    private OnEntrenamientoAddedListener listener;

    public interface OnEntrenamientoAddedListener {
        void onEntrenamientoAdded();
    }

    public void setOnEntrenamientoAddedListener(OnEntrenamientoAddedListener listener) {
        this.listener = listener;
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        LayoutInflater inflater = requireActivity().getLayoutInflater();
        View view = inflater.inflate(R.layout.fragment_nuevo_entrenamiento, null);

        editNombre = view.findViewById(R.id.editNombre);
        editDescripcion = view.findViewById(R.id.editDescripcion);
        editDetalles = view.findViewById(R.id.editDetalles);

        builder.setView(view)
                .setTitle("Nuevo Entrenamiento")
                .setPositiveButton("SAVE", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int id) {
                        guardarEntrenamiento();
                    }
                })
                .setNegativeButton("CANCEL", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        NuevoEntrenamientoDialogFragment.this.getDialog().cancel();
                    }
                });

        return builder.create();
    }

    private void guardarEntrenamiento() {
        String nombre = editNombre.getText().toString();
        String descripcion = editDescripcion.getText().toString();
        String detalles = editDetalles.getText().toString();

        // Imagen hardcodeada (usamos una por defecto)
        int imagenId = R.drawable.ic_default;

        // Crear nuevo entrenamiento
        Entrenamiento nuevo = new Entrenamiento(
                DataManager.getInstance().getNextId(),
                nombre,
                descripcion,
                imagenId,
                detalles
        );

        DataManager.getInstance().addEntrenamiento(nuevo);

        if (listener != null) {
            listener.onEntrenamientoAdded();
        }
    }
}
