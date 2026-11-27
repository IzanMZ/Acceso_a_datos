package com.ejercicio2.modelo;

public class Curso {
    private int codigoCurso;
    private String nombre;

    public Curso() {
    }

    public Curso(int codigoCurso, String nombre) {
        this.codigoCurso = codigoCurso;
        this.nombre = nombre;
    }

    public int getCodigoCurso() {
        return codigoCurso;
    }

    public void setCodigoCurso(int codigoCurso) {
        this.codigoCurso = codigoCurso;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    @Override
    public String toString() {
        return "Curso " + codigoCurso + " | " + nombre;
    }
}
