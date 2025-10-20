package edu.unir.rds.act1;

public class Equipo {
    public int num_titulares;
    public int num_suplentes;

    public Equipo() {}

    @Override
    public String toString() {
        return "Equipo base: " + num_titulares + " titulares y " + num_suplentes + " suplentes.";
    }
}
