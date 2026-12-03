package co.edu.udec.poo.adrian.orozco.ui;

import co.edu.udec.poo.adrian.orozco.domain.model.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsolaUI {
    private final Scanner scanner;
    private final List<Alumno> alumnos;
    private final List<Profesor> profesores;
    private final List<Curso> cursos;
    private final List<Evaluacion> evaluaciones;
    private final List<ResultadoEvaluacion> resultados;
    private final List<DisenoPractica> disenosPracticas;

    public ConsolaUI() {
        this.scanner = new Scanner(System.in);
        this.alumnos = new ArrayList<>();
        this.profesores = new ArrayList<>();
        this.cursos = new ArrayList<>();
        this.evaluaciones = new ArrayList<>();
        this.resultados = new ArrayList<>();
        this.disenosPracticas = new ArrayList<>();
        cargarDatosIniciales();
    }

    private void cargarDatosIniciales() {
        // Temas
        Tema t1 = new Tema("T01", "Encapsulamiento y Clases", "Fundamentos de POO", "Diapositivas y guía Java", "Básico");
        Tema t2 = new Tema("T02", "Herencia y Polimorfismo", "Jerarquías de clases", "Taller práctico", "Intermedio");

        // Asignatura
        Asignatura poo = new Asignatura("IS-204", "Programación Orientada a Objetos",
                "Diseño y desarrollo orientado a objetos en Java", 4, 2026, "2026-2", "Mar-Jue 8:00-10:00");
        poo.agregarTema(t1);
        poo.agregarTema(t2);

        // Curso
        Curso curso = new Curso("C-2026", "Ingeniería de Sistemas - Semestre III", 2026);
        curso.agregarAsignatura(poo);
        cursos.add(curso);

        // Profesor
        Profesor prof = new Profesor("1045678901", "Carlos Martínez", "cmartinez@udec.edu.co",
                "3001234567", "Ingeniería de Sistemas", "Docente Titular",
                LocalDate.of(2022, 2, 1), null);
        prof.agregarCurso(curso);
        prof.agregarAsignatura(poo);
        profesores.add(prof);

        // Alumnos
        Alumno a1 = new Alumno("2026001", "Adrián Orozco", "G1");
        Alumno a2 = new Alumno("2026002", "Laura Gómez", "G1");
        alumnos.add(a1);
        alumnos.add(a2);

        // Evaluaciones
        ControlEscrito control1 = new ControlEscrito("EV-01", LocalDate.of(2026, 10, 15), poo, 1, 10);
        control1.agregarTema(t1);
        evaluaciones.add(control1);

        Practica practica1 = new Practica("EV-02", LocalDate.of(2026, 11, 5), poo,
                "PR-01", "Sistema de Exámenes Académicos", "Intermedio", false);
        practica1.agregarTema(t1);
        practica1.agregarTema(t2);
        evaluaciones.add(practica1);

        // Diseño de Practica
        disenosPracticas.add(new DisenoPractica(prof, practica1, LocalDate.of(2026, 10, 28)));

        // Resultados
        resultados.add(new ResultadoEvaluacion(a1, control1, LocalDate.of(2026, 10, 15), 4.5, 4.8));
        resultados.add(new ResultadoEvaluacion(a1, practica1, LocalDate.of(2026, 11, 5), 4.9, 4.5));
        resultados.add(new ResultadoEvaluacion(a2, control1, LocalDate.of(2026, 10, 15), 4.0, 4.2));
    }

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n===== SISTEMA DE EXÁMENES ACADÉMICOS =====");
            System.out.println("1. Ver Cursos, Asignaturas y Temas");
            System.out.println("2. Ver Profesores y Diseños de Prácticas");
            System.out.println("3. Ver Alumnos y Resultados de Evaluaciones");
            System.out.println("4. Registrar nuevo Alumno");
            System.out.println("5. Registrar nuevo Resultado de Evaluación");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Ingrese un número válido: ");
                scanner.next();
            }
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> mostrarEstructuraAcademica();
                case 2 -> mostrarProfesoresYDisenos();
                case 3 -> mostrarAlumnosYResultados();
                case 4 -> registrarAlumno();
                case 5 -> registrarResultado();
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private void mostrarEstructuraAcademica() {
        System.out.println("\n--- CURSOS, ASIGNATURAS Y TEMAS ---");
        for (Curso c : cursos) {
            System.out.println(c);
            for (Asignatura a : c.getAsignaturas()) {
                System.out.println("  -> " + a);
                for (Tema t : a.getTemas()) {
                    System.out.println("     * " + t);
                }
            }
        }
    }

    private void mostrarProfesoresYDisenos() {
        System.out.println("\n--- PROFESORES ---");
        for (Profesor p : profesores) {
            System.out.println(p);
        }
        System.out.println("\n--- DISEÑOS DE PRÁCTICAS ---");
        for (DisenoPractica d : disenosPracticas) {
            System.out.println(d);
        }
    }

    private void mostrarAlumnosYResultados() {
        System.out.println("\n--- ALUMNOS ---");
        for (Alumno a : alumnos) {
            System.out.println(a);
        }
        System.out.println("\n--- EVALUACIONES REGISTRADAS ---");
        for (Evaluacion e : evaluaciones) {
            System.out.println(e);
        }
        System.out.println("\n--- RESULTADOS DE EVALUACIONES ---");
        for (ResultadoEvaluacion r : resultados) {
            System.out.println(r);
        }
    }

    private void registrarAlumno() {
        System.out.println("\n--- REGISTRAR ALUMNO ---");
        System.out.print("Número de matrícula: ");
        String matricula = scanner.nextLine();
        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();
        System.out.print("Grupo: ");
        String grupo = scanner.nextLine();

        Alumno nuevo = new Alumno(matricula, nombre, grupo);
        alumnos.add(nuevo);
        System.out.println("Alumno registrado: " + nuevo);
    }

    private void registrarResultado() {
        System.out.println("\n--- REGISTRAR RESULTADO ---");
        if (alumnos.isEmpty() || evaluaciones.isEmpty()) {
            System.out.println("No hay alumnos o evaluaciones disponibles.");
            return;
        }

        System.out.println("Seleccione el alumno:");
        for (int i = 0; i < alumnos.size(); i++) {
            System.out.println((i + 1) + ". " + alumnos.get(i).getNombre());
        }
        int idxAlumno = scanner.nextInt() - 1;

        System.out.println("Seleccione la evaluación:");
        for (int i = 0; i < evaluaciones.size(); i++) {
            System.out.println((i + 1) + ". " + evaluaciones.get(i));
        }
        int idxEval = scanner.nextInt() - 1;

        if (idxAlumno < 0 || idxAlumno >= alumnos.size() || idxEval < 0 || idxEval >= evaluaciones.size()) {
            System.out.println("Selección inválida.");
            return;
        }

        Evaluacion eval = evaluaciones.get(idxEval);
        if (eval instanceof ControlEscrito) {
            System.out.print("Nota Teórico-Conceptual (80%): ");
        } else {
            System.out.print("Nota Laboratorio (70%): ");
        }
        double nota1 = scanner.nextDouble();

        if (eval instanceof ControlEscrito) {
            System.out.print("Nota Redacción y Ortografía (20%): ");
        } else {
            System.out.print("Nota Eficiencia y Tiempo (30%): ");
        }
        double nota2 = scanner.nextDouble();
        scanner.nextLine();

        ResultadoEvaluacion res = new ResultadoEvaluacion(alumnos.get(idxAlumno), eval, LocalDate.now(), nota1, nota2);
        resultados.add(res);
        System.out.println("Resultado guardado: " + res);
    }
}