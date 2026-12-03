package co.edu.udec.poo.adrian.orozco.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Asignatura {
    private String codigo;
    private String nombre;
    private String descripcion;
    private int creditosAcademicos;
    private int anioAcademico;
    private String semestre;
    private String horarioClases;
    private List<Tema> temas;

    public Asignatura(String codigo, String nombre, String descripcion, int creditosAcademicos,
                      int anioAcademico, String semestre, String horarioClases) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.creditosAcademicos = creditosAcademicos;
        this.anioAcademico = anioAcademico;
        this.semestre = semestre;
        this.horarioClases = horarioClases;
        this.temas = new ArrayList<>();
    }

    public void agregarTema(Tema tema) {
        this.temas.add(tema);
    }

    public String getCodigo() {
        return codigo;
    }
    public String getNombre() {
        return nombre;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public int getCreditosAcademicos() {
        return creditosAcademicos;
    }
    public int getAnioAcademico() {
        return anioAcademico;
    }
    public String getSemestre() {
        return semestre;
    }
    public String getHorarioClases() {
        return horarioClases;
    }
    public List<Tema> getTemas() {
        return temas;
    }

    @Override
    public String toString() {
        return "Asignatura [Código=" + codigo + ", Nombre=" + nombre + ", Créditos=" + creditosAcademicos +
                ", Semestre=" + semestre + ", Temas=" + temas.size() + "]";
    }
}