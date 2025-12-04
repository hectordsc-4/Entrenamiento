package com.example.entrenamiento.model;

import java.io.Serializable;

public class Entrenamiento implements Serializable {
    private int id;
    private String nombre;
    private String descripcion;
    private int imagenId;
    private String detalles;

    public Entrenamiento(int id, String nombre, String descripcion, int imagenId, String detalles) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.imagenId = imagenId;
        this.detalles = detalles;
    }

    // Getters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public int getImagenId() { return imagenId; }
    public String getDetalles() { return detalles; }

    // Setters (opcional, pero recomendado)
    public void setId(int id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setImagenId(int imagenId) { this.imagenId = imagenId; }
    public void setDetalles(String detalles) { this.detalles = detalles; }
}