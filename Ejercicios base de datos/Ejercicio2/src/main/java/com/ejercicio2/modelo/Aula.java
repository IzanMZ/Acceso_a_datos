package com.ejercicio2.modelo;

public class Aula {
    private int codigoAula;
    private int piso;
    private int numeroPupitres;

    public Aula() {
    }

    public Aula(int codigoAula, int piso, int numeroPupitres) {
        this.codigoAula = codigoAula;
        this.piso = piso;
        this.numeroPupitres = numeroPupitres;
    }

    public int getCodigoAula() {
        return codigoAula;
    }

    public void setCodigoAula(int codigoAula) {
        this.codigoAula = codigoAula;
    }

    public int getPiso() {
        return piso;
    }

    public void setPiso(int piso) {
        this.piso = piso;
    }

    public int getNumeroPupitres() {
        return numeroPupitres;
    }

    public void setNumeroPupitres(int numeroPupitres) {
        this.numeroPupitres = numeroPupitres;
    }
    @Override
    public String toString() {
        return "Aula " + codigoAula + " | Piso: " + piso + " | Pupitres: " + numeroPupitres;
    }
}
