package co.edu.udec.poo.adrian.orozco.domain.model;

public class Alumno {
    private String numeroMatricula;
    private String nombre;
    private String grupo;

    public Alumno(String numeroMatricula, String nombre, String grupo) {
        this.numeroMatricula = numeroMatricula;
        this.nombre = nombre;
        this.grupo = grupo;
    }

    public String getNumeroMatricula() {
        return numeroMatricula;
    }

    public void setNumeroMatricula(String numeroMatricula)
    { this.numeroMatricula = numeroMatricula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    @Override
    public String toString() {
        return "Alumno [Matrícula=" + numeroMatricula + ", Nombre=" + nombre + ", Grupo=" + grupo + "]";
    }
}
