package edu.unir.rds.act1;

public class AlineacionFutbol implements Alineacion {
    private EquipoFutbol equipo;

    public AlineacionFutbol() {
        equipo = new EquipoFutbol();
    }

    @Override
    public void primeraLinea() {
        System.out.println("Linea de defensas");
        equipo.defensas[0] = "Jugador 1";
        equipo.defensas[1] = "Jugador 2";
        equipo.defensas[2] = "Jugador 3";
        equipo.defensas[3] = "Jugador 4";
    }

    @Override
    public void segundaLinea() {
        System.out.println("Linea de centros");
        equipo.centros[0] = "Jugador 5";
        equipo.centros[1] = "Jugador 6";
        equipo.centros[2] = "Jugador 7";
    }

    @Override
    public void terceraLinea() {
        System.out.println("Lineas de delanteros");
        equipo.delanteros[0] = "Jugador 8";
        equipo.delanteros[1] = "Jugador 9";
        equipo.delanteros[2] = "Jugador 10";
    }

    @Override
    public void suplentes() {
        System.out.println("Suplentes futbol: portero2, jugadores 11-20");
        equipo.suplentes.add("portero2");
        for (int i = 11; i <= 20; i++) {
            equipo.suplentes.add("jugador" + i);
        }
    }

    @Override
    public void portero() {
        System.out.println("Portero");
        equipo.portero = "Portero 1";
    }

    @Override
    public Equipo generarEquipo() {
        System.out.println("Se ha generado ya el equipo de futbol");
        return equipo;
    }
}
