package edu.unir.rds.act1;

import java.util.ArrayList;
import java.util.List;

public class EquipoLol extends Equipo {
    public String top;
    public String mid;
    public String jungla;
    public String adc;
    public String support;

    public List<String> suplentes;

    public EquipoLol() {
        this.num_titulares = 5;
        this.num_suplentes = 0;
        suplentes = new ArrayList<>();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Equipo: \n");
        if (jungla != null) sb.append(" jungla - ").append(jungla).append("\n");
        if (mid != null) sb.append(" mid - ").append(mid).append("\n");
        if (adc != null) sb.append(" adc - ").append(adc).append("\n");
        if (support != null) sb.append(" support - ").append(support).append("\n");
        if (top != null) sb.append(" top -").append(top).append("\n");
        return sb.toString();
    }
}
