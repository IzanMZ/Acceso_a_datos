package com.ejercicio2.modelo;

import java.time.LocalTime;


public class Horario {
    private int id;
    private int codigoAsignatura;
    private int codigoAula;
    private int mes;
    private int dia;
    private LocalTime hora;

    public Horario() {
    }

    public Horario(int id, int codigoAsignatura, int codigoAula, int mes, int dia, LocalTime hora) {
        this.id = id;
        this.codigoAsignatura = codigoAsignatura;
        this.codigoAula = codigoAula;
        this.mes = mes;
        this.dia = dia;
        this.hora = hora;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCodigoAsignatura() {
        return codigoAsignatura;
    }

    public void setCodigoAsignatura(int codigoAsignatura) {
        this.codigoAsignatura = codigoAsignatura;
    }

    public int getCodigoAula() {
        return codigoAula;
    }

    public void setCodigoAula(int codigoAula) {
        this.codigoAula = codigoAula;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }
    @Override
    public String toString() {
        return "Horario " + id +
                " | Asignatura: " + codigoAsignatura +
                " | Aula: " + codigoAula +
                " | Mes: " + mes + " Día: " + dia + " Hora: " + hora;
    }
}
