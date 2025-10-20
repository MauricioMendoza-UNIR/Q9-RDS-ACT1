package edu.unir.rds.act1;

public class AlineacionBaloncesto implements Alineacion {
    private EquipoBaloncesto equipo;

    public AlineacionBaloncesto() {
        equipo = new EquipoBaloncesto();
    }

    @Override
    public void primeraLinea() {
        System.out.println("Base: jugador 1");
        equipo.base = "Jugador 1";
    }

    @Override
    public void segundaLinea() {
        System.out.println("Pivot1: jugador 2. Pivot2: jugador 3");
        equipo.pivot1 = "Jugador 2";
        equipo.pivot2 = "Jugador 3";
    }

    @Override
    public void terceraLinea() {
        System.out.println("Alero1: jugador 4. Alero2: jugador 5");
        equipo.alero1 = "Jugador 4";
        equipo.alero2 = "Jugador 5";
    }

    @Override
    public void suplentes() {
        System.out.println("Suplentes balonesto: base2, pivot2.1, pivot2.2, alero2.1, alero2.2");
        equipo.suplentes.add("base2");
        equipo.suplentes.add("pivot2.1");
        equipo.suplentes.add("pivot2.2");
        equipo.suplentes.add("alero2.1");
        equipo.suplentes.add("alero2.2");
    }

    @Override
    public void portero() {
        System.out.println("Baloncesto no tiene portero");
    }

    @Override
    public Equipo generarEquipo() {
        System.out.println("Se ha generado ya el equipo de basket");
        return equipo;
    }
}
