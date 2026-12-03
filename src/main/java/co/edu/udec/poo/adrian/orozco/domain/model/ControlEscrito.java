package co.edu.udec.poo.adrian.orozco.domain.model;

import java.time.LocalDate;

public class ControlEscrito extends Evaluacion {
    private int numeroControl;
    private int numeroPreguntas;
    private double ponderacionTeoricoConceptual = 0.80;
    private double ponderacionRedaccionOrtografia = 0.20;

    public ControlEscrito(String id, LocalDate fecha, Asignatura asignatura, int numeroControl, int numeroPreguntas) {
        super(id, "Escrito", fecha, asignatura);
        this.numeroControl = numeroControl;
        this.numeroPreguntas = numeroPreguntas;
    }

    @Override
    public double calcularNotaFinal(double notaTeorica, double notaRedaccion) {
        return (notaTeorica * ponderacionTeoricoConceptual) + (notaRedaccion * ponderacionRedaccionOrtografia);
    }

    public int getNumeroControl() {
        return numeroControl;
    }
    public int getNumeroPreguntas() {
        return numeroPreguntas;
    }
    public double getPonderacionTeoricoConceptual() {
        return ponderacionTeoricoConceptual;
    }
    public double getPonderacionRedaccionOrtografia() {
        return ponderacionRedaccionOrtografia;
    }

    @Override
    public String toString() {
        return "ControlEscrito #" + numeroControl + " [ID=" + id + ", Preguntas=" + numeroPreguntas +
                ", Fecha=" + fecha + ", Asignatura=" + asignatura.getNombre() + ", Temas=" + temas.size() + "]";
    }
}
