package edu.unir.rds.act1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EquipoFutbol extends Equipo {
    public String portero;
    public String[] defensas = new String[5];
    public String[] centros = new String[5];
    public String[] delanteros = new String[5];

    public List<String> suplentes;

    public EquipoFutbol() {
        this.num_titulares = 11;
        this.num_suplentes = 11;
        Arrays.fill(defensas, null);
        Arrays.fill(centros, null);
        Arrays.fill(delanteros, null);
        this.suplentes = new ArrayList<>();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("El equipo titular es el siguiente:\n");
        sb.append(" portero - ").append(portero).append("\n");
        for (int i = 0; i < defensas.length; i++) {
            sb.append(" defensa ").append(i+1).append(" ").append(defensas[i]).append("\n");
        }
        for (int i = 0; i < centros.length; i++) {
            sb.append(" centro ").append(i+1).append(" ").append(centros[i]).append("\n");
        }
        for (int i = 0; i < delanteros.length; i++) {
            sb.append(" delantero ").append(i+1).append(" ").append(delanteros[i]).append("\n");
        }
        sb.append(" El equipo suplente es el siguiente:  \n");
        for (int i = 0; i < suplentes.size(); i++) {
            sb.append(" ").append(suplentes.get(i));
            if (i < suplentes.size()-1) sb.append(",\n");
        }
        sb.append("\n");
        return sb.toString();
    }
}
