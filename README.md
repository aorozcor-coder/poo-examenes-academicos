# Sistema de Exámenes Académicos (Ejercicio 16)

Proyecto desarrollado en Java (Maven) para la asignatura de Programación Orientada a Objetos (POO) - Universidad de Cartagena.

**Autor:** Adrián Orozco  
**Paquete base:** `co.edu.udec.poo.adrian.orozco`

## Estructura del Proyecto
- `domain.model`: Clases del modelo de dominio (`Alumno`, `Tema`, `Asignatura`, `Curso`, `Profesor`, `Evaluacion`, `ControlEscrito`, `Practica`, `ResultadoEvaluacion`, `DisenoPractica`).
- `ui`: Interfaz de consola interactiva (`ConsolaUI`).
- `Main`: Punto de entrada de la aplicación.

## Conceptos de POO Aplicados
- **Encapsulamiento:** Atributos privados/protegidos con getters y setters.
- **Herencia y Polimorfismo:** Clase abstracta `Evaluacion` extendida por `ControlEscrito` y `Practica`, con cálculo polimórfico de `calcularNotaFinal()`.
- **Composición y Agregación:** Relaciones entre `Curso`, `Asignatura`, `Tema` y `Profesor`.
- **Clases de Asociación:** `ResultadoEvaluacion` y `DisenoPractica`.

## Ejecución
Ejecutar la clase `co.edu.udec.poo.adrian.orozco.Main` desde IntelliJ IDEA o compilar con Maven (`mvn compile`).