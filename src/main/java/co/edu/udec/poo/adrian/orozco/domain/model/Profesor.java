package co.edu.udec.poo.adrian.orozco.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Profesor {
    private String dni;
    private String nombre;
    private String correoElectronico;
    private String telefono;
    private String departamentoAcademico;
    private String cargo;
    private LocalDate fechaInicioContrato;
    private LocalDate fechaFinContrato;
    private List<Curso> cursos;
    private List<Asignatura> asignaturas;

    public Profesor(String dni, String nombre, String correoElectronico, String telefono,
                    String departamentoAcademico, String cargo, LocalDate fechaInicioContrato, LocalDate fechaFinContrato) {
        this.dni = dni;
        this.nombre = nombre;
        this.correoElectronico = correoElectronico;
        this.telefono = telefono;
        this.departamentoAcademico = departamentoAcademico;
        this.cargo = cargo;
        this.fechaInicioContrato = fechaInicioContrato;
        this.fechaFinContrato = fechaFinContrato;
        this.cursos = new ArrayList<>();
        this.asignaturas = new ArrayList<>();
    }

    public void agregarCurso(Curso curso) {
        this.cursos.add(curso);
    }

    public void agregarAsignatura(Asignatura asignatura) {
        this.asignaturas.add(asignatura);
    }

    public String getDni() {
        return dni;
    }
    public String getNombre() {
        return nombre;
    }
    public String getCorreoElectronico() {
        return correoElectronico;
    }
    public String getTelefono() {
        return telefono;
    }
    public String getDepartamentoAcademico() {
        return departamentoAcademico;
    }
    public String getCargo() {
        return cargo;
    }
    public LocalDate getFechaInicioContrato() {
        return fechaInicioContrato;
    }
    public LocalDate getFechaFinContrato() {
        return fechaFinContrato;
    }
    public List<Curso> getCursos() {
        return cursos;
    }
    public List<Asignatura> getAsignaturas() {
        return asignaturas;
    }

    @Override
    public String toString() {
        return "Profesor [DNI=" + dni + ", Nombre=" + nombre + ", Depto=" + departamentoAcademico +
                ", Cargo=" + cargo + ", Inicio=" + fechaInicioContrato +
                ", Fin=" + (fechaFinContrato != null ? fechaFinContrato : "Activo") + "]";
    }
}
