package co.edu.udec.poo.adrian.orozco.domain.model;

import java.time.LocalDate;

public class ResultadoEvaluacion {
    private Alumno alumno;
    private Evaluacion evaluacion;
    private LocalDate fechaRealizacion;
    private double notaComponente1;
    private double notaComponente2;
    private double notaFinal;

    public ResultadoEvaluacion(Alumno alumno, Evaluacion evaluacion, LocalDate fechaRealizacion,
                               double notaComponente1, double notaComponente2) {
        this.alumno = alumno;
        this.evaluacion = evaluacion;
        this.fechaRealizacion = fechaRealizacion;
        this.notaComponente1 = notaComponente1;
        this.notaComponente2 = notaComponente2;
        this.notaFinal = evaluacion.calcularNotaFinal(notaComponente1, notaComponente2);
    }

    public Alumno getAlumno() {
        return alumno;
    }
    public Evaluacion getEvaluacion() {
        return evaluacion;
    }
    public LocalDate getFechaRealizacion() {
        return fechaRealizacion;
    }
    public double getNotaComponente1() {
        return notaComponente1;
    }
    public double getNotaComponente2() {
        return notaComponente2;
    }
    public double getNotaFinal() {
        return notaFinal;
    }

    @Override
    public String toString() {
        return "Resultado [Alumno=" + alumno.getNombre() + ", Evaluación=" + evaluacion.getId() +
                " (" + evaluacion.getTipo() + "), Fecha=" + fechaRealizacion +
                ", Nota Final=" + String.format("%.2f", notaFinal) + "]";
    }
}