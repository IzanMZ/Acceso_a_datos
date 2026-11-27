package com.ejercicio2.modelo;

public class Matricula {
    private int id;
    private String dniAlumno;
    private int codigoAsignatura;
    private Double calificacion;
    private String incidencias;

    public Matricula() {
    }

    public Matricula(int id, String dniAlumno, int codigoAsignatura, Double calificacion, String incidencias) {
        this.id = id;
        this.dniAlumno = dniAlumno;
        this.codigoAsignatura = codigoAsignatura;
        this.calificacion = calificacion;
        this.incidencias = incidencias;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDniAlumno() {
        return dniAlumno;
    }

    public void setDniAlumno(String dniAlumno) {
        this.dniAlumno = dniAlumno;
    }

    public int getCodigoAsignatura() {
        return codigoAsignatura;
    }

    public void setCodigoAsignatura(int codigoAsignatura) {
        this.codigoAsignatura = codigoAsignatura;
    }

    public Double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(Double calificacion) {
        this.calificacion = calificacion;
    }

    public String getIncidencias() {
        return incidencias;
    }

    public void setIncidencias(String incidencias) {
        this.incidencias = incidencias;
    }
    @Override
    public String toString() {
        return "Matrícula " + id +
                " | Alumno: " + dniAlumno +
                " | Asignatura: " + codigoAsignatura +
                " | Nota: " + (calificacion != null ? calificacion : "sin calificar") +
                " | Incidencias: " + (incidencias != null && !incidencias.isEmpty() ? incidencias : "ninguna");
    }
}
