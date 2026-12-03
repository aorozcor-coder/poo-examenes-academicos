package co.edu.udec.poo.adrian.orozco.domain.model;

import java.time.LocalDate;

public class DisenoPractica {
    private Profesor profesor;
    private Practica practica;
    private LocalDate fechaDiseno;

    public DisenoPractica(Profesor profesor, Practica practica, LocalDate fechaDiseno) {
        this.profesor = profesor;
        this.practica = practica;
        this.fechaDiseno = fechaDiseno;
    }

    public Profesor getProfesor() {
        return profesor;
    }
    public Practica getPractica() {
        return practica;
    }
    public LocalDate getFechaDiseno() {
        return fechaDiseno;
    }

    @Override
    public String toString() {
        return "DiseñoPractica [Profesor=" + profesor.getNombre() + ", Práctica=" + practica.getTitulo() +
                ", Fecha Diseño=" + fechaDiseno + "]";
    }
}
