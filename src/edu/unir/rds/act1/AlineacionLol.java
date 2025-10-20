package edu.unir.rds.act1;

public class AlineacionLol implements Alineacion {
    private EquipoLol equipo;

    public AlineacionLol() {
        equipo = new EquipoLol();
    }

    @Override
    public void primeraLinea() {
        System.out.println("Top: jugador 1");
        equipo.top = "Jugador 1";
    }

    @Override
    public void segundaLinea() {
        System.out.println("Mid: jugador 2");
        equipo.mid = "Jugador 2";
        System.out.println("Jungla: jugador 5");
        equipo.jungla = "Jugador 5";
    }

    @Override
    public void terceraLinea() {
        System.out.println("Bot1: jugador 3. Bot2: jugador 4");
        equipo.adc = "Jugador 3";
        equipo.support = "Jugador 4";
    }

    @Override
    public void suplentes() {
        System.out.println("Lol no tiene suplementes");
    }

    @Override
    public void portero() {
        System.out.println("Lol no tiene portero");
    }

    @Override
    public Equipo generarEquipo() {
        System.out.println("Se ha generado ya el equiop de Lol");
        return equipo;
    }
}
