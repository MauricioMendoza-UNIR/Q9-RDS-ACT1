package edu.unir.rds.act1;

import java.util.ArrayList;
import java.util.List;

public class EquipoBaloncesto extends Equipo {
    public String base;
    public String pivot1;
    public String pivot2;
    public String alero1;
    public String alero2;
    public List<String> suplentes;

    public EquipoBaloncesto() {
        this.num_titulares = 5;
        this.num_suplentes = 5;
        suplentes = new ArrayList<>();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("El equipo titular es el siguiente :\n");
        sb.append(" base - ").append(base).append("\n");
        sb.append(" pivot 1 - ").append(pivot1).append("\n");
        sb.append(" pivot 2 - ").append(pivot2).append("\n");
        sb.append(" alero 1 - ").append(alero1).append("\n");
        sb.append(" alero 2 - ").append(alero2).append("\n");
        sb.append("El equipo suplente es el siguiente: ");
        for (int i = 0; i < suplentes.size(); i++) {
            sb.append(suplentes.get(i));
            if (i < suplentes.size()-1) sb.append(", ");
        }
        sb.append("\n");
        return sb.toString();
    }
}
