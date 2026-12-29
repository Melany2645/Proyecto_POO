package negocio;

import modelo.Curso;

/**
 * Controlador
 */
public class Controlador {
    private gestorCursos gestor;

    public Controlador() {
        this.gestor = new gestorCursos();
    }

    public boolean agregarCurso(String nombre, String codigo, int creditos) {
        Curso curso = new Curso(nombre, codigo, creditos);
        return gestor.agregarCurso(curso);
    }

    public void eliminarCurso(String codigo) {
        gestor.eliminarCurso(codigo);
    }

    public Curso buscarCurso(String codigo) {
        return gestor.buscarCurso(codigo);
    }

    public String obtenerCursosSegunCreditos(int creditos) {
        return gestor.obtenerCursosSegunCreditod(creditos);
    }

    public String mostrarCursos() {
        return gestor.mostrarCursos();
    }
}
