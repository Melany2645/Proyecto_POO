package negocio;

import modelo.Curso;
import modelo.Estudiante;
import modelo.GradoAcademico;
import modelo.Profesor;

/**
 * Coordina los gestores y es el único acceso de la vista a las operaciones.
 */
public class Controlador {
    private gestorCursos gestor;
    private GestorEstudiantes gestorEstudiantes;
    private GestorProfesores gestorProfesores;

    public Controlador() {
        this.gestor = new gestorCursos();
        this.gestorEstudiantes = new GestorEstudiantes();
        this.gestorProfesores = new GestorProfesores();
    }

    // Cursos

    public boolean agregarCurso(String nombre, String codigo, int creditos) {
        Curso curso = new Curso(nombre, codigo, creditos);
        return gestor.agregarCurso(curso);
    }

    public boolean modificarCurso(String codigo, String nombre, int creditos) {
        return gestor.modificarCurso(codigo, nombre, creditos);
    }

    public boolean eliminarCurso(String codigo) {
        return gestor.eliminarCurso(codigo);
    }

    public Curso buscarCurso(String codigo) {
        return gestor.buscarCurso(codigo);
    }

    public String buscarCursosPorParteDelNombre(String parteNombre) {
        return gestor.buscarCursosPorParteDelNombre(parteNombre);
    }

    public String obtenerCursosSegunCreditos(int creditos) {
        return gestor.obtenerCursosSegunCreditod(creditos);
    }

    public String obtenerCursosSegunCreditos(int minimo, int maximo) {
        return gestor.obtenerCursosSegunCreditod(minimo, maximo);
    }

    public String mostrarCursos() {
        return gestor.mostrarCursos();
    }

    // Estudiantes

    public boolean registrarEstudiante(String nombre, String carne, String correo) {
        Estudiante estudiante = new Estudiante(nombre, carne, correo);
        return gestorEstudiantes.registrarEstudiante(estudiante);
    }

    public String buscarEstudiantePorCarne(String carne) {
        return gestorEstudiantes.buscarEstudiantePorCarne(carne);
    }

    public String buscarEstudiantePorParteDelNombre(String parteNombre) {
        return gestorEstudiantes.buscarEstudiantePorParteDelNombre(parteNombre);
    }

    public boolean modificarCorreoDeEstudiante(String carne, String nuevoCorreo) {
        return gestorEstudiantes.modificarCorreoDeEstudiante(carne, nuevoCorreo);
    }

    public boolean eliminarEstudiante(String carne) {
        return gestorEstudiantes.eliminarEstudiante(carne);
    }

    public String listarEstudiantes() {
        return gestorEstudiantes.listarEstudiantes();
    }

    // Profesores

    public boolean registrarProfesor(int id, String nombre, String correo, GradoAcademico gradoAcademico) {
        Profesor profesor = new Profesor(id, nombre, correo, gradoAcademico);
        return gestorProfesores.registrarProfesor(profesor);
    }

    public String buscarProfesorPorId(int id) {
        return gestorProfesores.buscarProfesorPorId(id);
    }

    public String listarProfesoresPorGradoAcademico(GradoAcademico gradoAcademico) {
        return gestorProfesores.listarProfesoresPorGradoAcademico(gradoAcademico);
    }

    /**
     * Carga los cursos, estudiantes y profesores de ejemplo.
     */
    public void cargarDatosIniciales() {
        agregarCurso("Programación Orientada a Objetos", "IC2101", 3);
        agregarCurso("Estructuras de Datos", "IC2001", 4);
        agregarCurso("Introducción a la Programación", "IC1802", 3);
        agregarCurso("Taller de Programación", "IC1803", 3);
        agregarCurso("Bases de Datos I", "IC4301", 4);
        agregarCurso("Cálculo Diferencial e Integral", "MA1102", 4);
        agregarCurso("Matemática Discreta", "MA1403", 4);
        agregarCurso("Comunicación Escrita", "CI1106", 2);

        registrarEstudiante("Ana Mora Solís", "2026000001", "ana.mora@example.com");
        registrarEstudiante("Bruno Castro Vega", "2026000002", "bruno.castro@example.com");
        registrarEstudiante("Carla Rojas Núñez", "2026000003", "carla.rojas@example.com");
        registrarEstudiante("Diego Salas Arias", "2026000004", "diego.salas@example.com");
        registrarEstudiante("Elena Vargas Ruiz", "2026000005", "elena.vargas@example.com");
        registrarEstudiante("Fabio Jiménez Soto", "2026000006", "fabio.jimenez@example.com");
        registrarEstudiante("Gloria Méndez Cruz", "2026000007", "gloria.mendez@example.com");
        registrarEstudiante("Hugo Campos León", "2026000008", "hugo.campos@example.com");
        registrarEstudiante("Irene Quesada Mora", "2026000009", "irene.quesada@example.com");
        registrarEstudiante("Javier Araya Brenes", "2026000010", "javier.araya@example.com");

        registrarProfesor(1001, "Laura Chaves Pérez", "laura.chaves@example.com", GradoAcademico.LICENCIATURA);
        registrarProfesor(1002, "Mario Ureña Gómez", "mario.urena@example.com", GradoAcademico.MAESTRIA);
        registrarProfesor(1003, "Nadia Herrera Lobo", "nadia.herrera@example.com", GradoAcademico.MAESTRIA);
        registrarProfesor(1004, "Óscar Porras Díaz", "oscar.porras@example.com", GradoAcademico.DOCTORADO);
    }
}
