package vista;

import modelo.Curso;
import modelo.Estudiante;
import modelo.TipoAsistencia;
import modelo.Asistencia;

public class main {
    public static void main(String[] args) {

        Curso curso = new Curso();
        curso.setNombre("Programacion Orientada a Objetos");
        curso.setCodigo("POO");
        curso.setCreditos(3);

        Estudiante estudiante = new Estudiante("Melany", "202500000", "Ingenieria en Computacion");

        Asistencia asistencia = new Asistencia( 
                java.time.LocalDate.of(2023, 10, 1),
                TipoAsistencia.PRESENTE
        );

        System.out.println(curso.toString());
        System.out.println(estudiante.toString());
        System.out.println(asistencia.toString());

    }
}
