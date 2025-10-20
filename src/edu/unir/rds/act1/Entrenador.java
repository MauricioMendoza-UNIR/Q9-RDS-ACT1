package edu.unir.rds.act1;

public class Entrenador {
    private Alineacion builder;

    public Entrenador(Alineacion builder) {
        this.builder = builder;
    }

    public Equipo decideAlineacion() {
        builder.primeraLinea();
        builder.segundaLinea();
        builder.terceraLinea();
        builder.suplentes();
        builder.portero();
        return builder.generarEquipo();
    }
}
