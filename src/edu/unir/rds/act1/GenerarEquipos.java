package edu.unir.rds.act1;

public class GenerarEquipos {
    public static void main(String[] args) {
        System.out.println("---------------------------------------------------------------");
        System.out.println("UNIR - La Universidad en Internet");
        System.out.println("Ing. en Sistemas Computacionales");
        System.out.println("Asignatura:   Reutilizacion de Software");
        System.out.println("Actividad 1:  Patrones de creacion");
        System.out.println("Alumno:       Mauricio Mendoza Martinez");
        System.out.println("Profesor:     Jose Jorge Almeida Perez");
        System.out.println("---------------------------------------------------------------");

        System.out.println("\n");
        AlineacionLol roasterLol = new AlineacionLol();
        AlineacionFutbol listaFutbol = new AlineacionFutbol();
        Entrenador coachLol = new Entrenador(roasterLol);
        System.out.println("= Diseñando equipo de lol ==============================");
        Equipo eb = coachLol.decideAlineacion();
        System.out.println("\n");
        System.out.println("- Equipo de lol ----------------------------------------");
        System.out.println(eb.toString());

        Entrenador misterFutbol = new Entrenador(listaFutbol);
        System.out.println("= Diseñando equipo de futbol ===========================");
        Equipo ef = misterFutbol.decideAlineacion();
        System.out.println("\n");
        System.out.println("- Equipo de fútbol -------------------------------------");
        System.out.println(ef.toString());

        AlineacionBaloncesto listaBasket = new AlineacionBaloncesto();
        Entrenador misterBasket = new Entrenador(listaBasket);
        System.out.println("= Diseñando equipo de baloncesto =======================");
        Equipo el = misterBasket.decideAlineacion();
        System.out.println("\n");
        System.out.println("- Equipo de baloncesto ---------------------------------");
        System.out.println(el.toString());
    }
}
