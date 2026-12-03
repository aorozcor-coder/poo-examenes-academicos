package co.edu.udec.poo.adrian.orozco.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Curso {
    private String id;
    private String nombre;
    private int anioAcademico;
    private List<Asignatura> asignaturas;

    public Curso(String id, String nombre, int anioAcademico) {
        this.id = id;
        this.nombre = nombre;
        this.anioAcademico = anioAcademico;
        this.asignaturas = new ArrayList<>();
    }

    public void agregarAsignatura(Asignatura asignatura) {
        this.asignaturas.add(asignatura);
    }

    public String getId() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }
    public int getAnioAcademico() {
        return anioAcademico;
    }
    public List<Asignatura> getAsignaturas() {
        return asignaturas;
    }

    @Override
    public String toString() {
        return "Curso [ID=" + id + ", Nombre=" + nombre + ", Año=" + anioAcademico +
                ", Asignaturas=" + asignaturas.size() + "]";
    }
}
