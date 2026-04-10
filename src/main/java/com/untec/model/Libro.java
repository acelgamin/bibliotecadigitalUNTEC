package com.untec.model;

public class Libro {
    private int id;
    private String titulo;
    private String autor;
    private String disponibilidad;

    // Constructor vacío
    public Libro() {}

    // Constructor con datos
    public Libro(int id, String titulo, String autor, String disponibilidad) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.disponibilidad = disponibilidad;
    }

    // Getters y Setters (¡Muy importantes!)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    public String getDisponibilidad() { return disponibilidad; }
    public void setDisponibilidad(String disponibilidad) { this.disponibilidad = disponibilidad; }
}
