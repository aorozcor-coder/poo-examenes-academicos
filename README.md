# Sistema de Gestión de Exámenes Académicos

**Universidad de Cartagena**  
**Programa:** Ingeniería de Software  
**Asignatura:** Programación Orientada a Objetos  
**Proyecto:** Unidad 4 – Del caso de estudio a una aplicación Java (Ejercicio 16)

---

## Descripción del proyecto
Este proyecto consiste en el desarrollo de una aplicación en Java para gestionar la organización, aplicación y calificación de exámenes académicos.

El sistema permite administrar cursos, asignaturas, temas, profesores, alumnos, evaluaciones (controles escritos y prácticas), el diseño de prácticas y los resultados obtenidos por cada estudiante.

La aplicación está desarrollada utilizando Java bajo Maven, aplicando los principios fundamentales de la Programación Orientada a Objetos: abstracción, encapsulamiento, herencia, polimorfismo, composición, agregación y clases de asociación.

## Objetivo
Desarrollar un sistema que permita organizar y administrar la información académica de evaluaciones, facilitando el registro, la consulta y el cálculo ponderado de calificaciones de alumnos, docentes, asignaturas y cursos.

## Tecnologías utilizadas
- **Lenguaje:** Java 17.
- **Entorno de desarrollo:** IntelliJ IDEA.
- **Gestor de proyectos:** Apache Maven.
- **Interfaz de usuario:** Consola interactiva (`ConsolaUI`).
- **Control de versiones:** Git y GitHub.

## Organización y Arquitectura del proyecto
- **`Main`**: punto de entrada de la aplicación.
- **`domain.model`**: contiene las 10 clases que representan las entidades del dominio académico y sus relaciones.
- **`ui`**: contiene la interfaz de consola interactiva y la carga de datos iniciales.

```text
src/main/java/co/edu/udec/poo/adrian/orozco/
├── Main.java                       # Punto de entrada de la aplicación
├── domain/
│   └── model/
│       ├── Alumno.java             # Datos del estudiante
│       ├── Tema.java               # Unidades temáticas de una asignatura
│       ├── Asignatura.java         # Composición de temas
│       ├── Curso.java              # Agregación de asignaturas
│       ├── Profesor.java           # Docente asociado a cursos y asignaturas
│       ├── Evaluacion.java         # Clase abstracta base para evaluaciones
│       ├── ControlEscrito.java     # Subclase de Evaluacion (80% Teoría / 20% Redacción)
│       ├── Practica.java           # Subclase de Evaluacion (70% Lab / 30% Eficiencia)
│       ├── ResultadoEvaluacion.java# Clase de asociación Alumno ↔ Evaluación
│       └── DisenoPractica.java     # Clase de asociación Profesor ↔ Práctica
└── ui/
    └── ConsolaUI.java              # Interfaz interactiva por consola y datos de prueba