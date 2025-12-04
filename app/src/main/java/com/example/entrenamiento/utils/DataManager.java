package com.example.entrenamiento.utils;

import com.example.entrenamiento.R;
import com.example.entrenamiento.model.Entrenamiento;
import java.util.ArrayList;
import java.util.List;

public class DataManager {
    private static DataManager instance;
    private List<Entrenamiento> entrenamientos;
    private int nextId = 5;

    private DataManager() {
        entrenamientos = new ArrayList<>();
        inicializarEntrenamientos();
    }

    public static DataManager getInstance() {
        if (instance == null) {
            instance = new DataManager();
        }
        return instance;
    }

    private void inicializarEntrenamientos() {
        // CORREGIR: Usar los drawables específicos, NO ic_default para todos
        entrenamientos.add(new Entrenamiento(1, "Pilates",
                "Entrenamiento de fuerza y flexibilidad",
                R.drawable.ic_pilates,  // CAMBIADO
                "El Pilates es un método de ejercicio y movimiento físico."));

        entrenamientos.add(new Entrenamiento(2, "Powerlifting",
                "Levantamiento de pesas máximo",
                R.drawable.ic_powerlifting,  // CAMBIADO
                "Deporte de fuerza con sentadilla, press de banca y peso muerto."));

        entrenamientos.add(new Entrenamiento(3, "Yoga",
                "Meditación y posturas",
                R.drawable.ic_yoga,  // CAMBIADO
                "Práctica física, mental y espiritual originada en India."));

        entrenamientos.add(new Entrenamiento(4, "Crossfit",
                "Alta intensidad variada",
                R.drawable.ic_crossfit,  // CAMBIADO
                "Programa de fuerza basado en ejercicios funcionales."));
    }

    public List<Entrenamiento> getEntrenamientos() {
        return new ArrayList<>(entrenamientos);
    }

    public void addEntrenamiento(Entrenamiento entrenamiento) {
        entrenamientos.add(entrenamiento);
        nextId++;
    }

    public int getNextId() {
        return nextId;
    }
}