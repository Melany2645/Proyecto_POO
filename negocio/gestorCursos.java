package negocio;

import java.util.ArrayList;
import modelo.Curso;

public class gestorCursos {
    public ArrayList<Curso> cursos;

    public gestorCursos() {
        this.cursos = new ArrayList<>();
    }

    public boolean agregarCurso(Curso curso) {
        for (Curso c : cursos) {
            if (c.getCodigo().equals(curso.getCodigo())) {
                return false; // El curso ya existe
            }
        }
        cursos.add(curso);
        return true;
    }

    public boolean eliminarCurso(String codigo) {
        for (Curso c : cursos) {
            if (c.getCodigo().equals(codigo)) {
                cursos.remove(c);
                return true; // Curso eliminado
            }
        }
        return false; // Curso no encontrado
    }

    public Curso buscarCurso(String codigo) {
        for (Curso c : cursos) {
            if (c.getCodigo().equals(codigo)) {
                return c; // Curso encontrado
            }
        }
        return null; // Curso no encontrado
    }

    public String obtenerCursosSegunCreditod(int creditos) {
        String respuesta = "";
        for (Curso c : cursos) {
            if (c.getCreditos() == creditos) {
                respuesta += c.toString() + "\n";
            }
        }
        return respuesta;
    }

    public String mostrarCursos() {
        String respuesta = "";
        for (Curso c : cursos) {
            respuesta += c.toString() + "\n";
        }
        return respuesta;
    }
}
