package co.edu.udec.poo.adrian.orozco.domain.model;

import java.time.LocalDate;

public class Practica extends Evaluacion {
    private String codigo;
    private String titulo;
    private String nivelDificultad;
    private boolean esGrupal;
    private double ponderacionLaboratorio = 0.70;
    private double ponderacionEficienciaTiempo = 0.30;

    public Practica(String id, LocalDate fecha, Asignatura asignatura, String codigo,
                    String titulo, String nivelDificultad, boolean esGrupal) {
        super(id, "Practico", fecha, asignatura);
        this.codigo = codigo;
        this.titulo = titulo;
        this.nivelDificultad = nivelDificultad;
        this.esGrupal = esGrupal;
    }

    @Override
    public double calcularNotaFinal(double notaLab, double notaEficiencia) {
        return (notaLab * ponderacionLaboratorio) + (notaEficiencia * ponderacionEficienciaTiempo);
    }

    public String getCodigo() {
        return codigo;
    }
    public String getTitulo() {
        return titulo;
    }
    public String getNivelDificultad() {
        return nivelDificultad;
    }
    public boolean isEsGrupal() {
        return esGrupal;
    }
    public double getPonderacionLaboratorio() {
        return ponderacionLaboratorio;
    }
    public double getPonderacionEficienciaTiempo() {
        return ponderacionEficienciaTiempo;
    }

    @Override
    public String toString() {
        return "Practica [" + codigo + " - " + titulo + ", Dificultad=" + nivelDificultad +
                ", Modalidad=" + (esGrupal ? "Grupal" : "Individual") +
                ", Asignatura=" + asignatura.getNombre() + "]";
    }
}
