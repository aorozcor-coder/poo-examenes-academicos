package co.edu.udec.poo.adrian.orozco.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Evaluacion {
    protected String id;
    protected String tipo;
    protected LocalDate fecha;
    protected Asignatura asignatura;
    protected List<Tema> temas;

    public Evaluacion(String id, String tipo, LocalDate fecha, Asignatura asignatura) {
        this.id = id;
        this.tipo = tipo;
        this.fecha = fecha;
        this.asignatura = asignatura;
        this.temas = new ArrayList<>();
    }

    public void agregarTema(Tema tema) {
        this.temas.add(tema);
    }

    public abstract double calcularNotaFinal(double notaComp1, double notaComp2);

    public String getId() {
        return id;
    }
    public String getTipo() {
        return tipo;
    }
    public LocalDate getFecha() {
        return fecha;
    }
    public Asignatura getAsignatura() {
        return asignatura;
    }
    public List<Tema> getTemas() {
        return temas;
    }
}
