package com.ejercicio2.modelo;

public class Asignatura {
    private int codigoAsignatura;
    private String nombre;
    private int horasSemanales;
    private Profesor profesor;
    private Curso curso;

    public Asignatura() {
    }

    public Asignatura(int codigoAsignatura, String nombre, int horasSemanales, Profesor profesor, Curso curso) {
        this.codigoAsignatura = codigoAsignatura;
        this.nombre = nombre;
        this.horasSemanales = horasSemanales;
        this.profesor = profesor;
        this.curso = curso;
    }

    public int getCodigoAsignatura() {
        return codigoAsignatura;
    }

    public void setCodigoAsignatura(int codigoAsignatura) {
        this.codigoAsignatura = codigoAsignatura;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getHorasSemanales() {
        return horasSemanales;
    }

    public void setHorasSemanales(int horasSemanales) {
        this.horasSemanales = horasSemanales;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }
    @Override
    public String toString() {
        return "Asignatura " + codigoAsignatura + " | " + nombre +
                " | Horas/semana: " + horasSemanales +
                " | Profesor: " + (profesor != null ? profesor.getNombre() + " " + profesor.getApellidos() : "-") +
                " | Curso: " + (curso != null ? curso.getNombre() : "-");
    }
}
