package co.edu.uniquindio.poo.veterinaria1.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Historial clínico de una mascota. */
public class Historial {
    private final List<Consulta> consultas = new ArrayList<>();

    /** Agrega una consulta realizada al historial. */
    public void agregarConsulta(Consulta consulta) {
        consultas.add(consulta);
    }

    /** Retorna una vista inmutable del historial. */
    public List<Consulta> getConsultas() {
        return Collections.unmodifiableList(consultas);
    }
}