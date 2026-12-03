package co.edu.udec.poo.adrian.orozco.domain.model;

public class Tema {
    private String id;
    private String nombre;
    private String descripcion;
    private String recursosAsociados;
    private String nivelDificultad;

    public Tema(String id, String nombre, String descripcion, String recursosAsociados, String nivelDificultad) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.recursosAsociados = recursosAsociados;
        this.nivelDificultad = nivelDificultad;
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getRecursosAsociados() {
        return recursosAsociados;
    }
    public void setRecursosAsociados(String recursosAsociados) {
        this.recursosAsociados = recursosAsociados;
    }

    public String getNivelDificultad() {
        return nivelDificultad;
    }
    public void setNivelDificultad(String nivelDificultad) {
        this.nivelDificultad = nivelDificultad;
    }

    @Override
    public String toString() {
        return "Tema [ID=" + id + ", Nombre=" + nombre + ", Dificultad=" + nivelDificultad + "]";
    }
}
