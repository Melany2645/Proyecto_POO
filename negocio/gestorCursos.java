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

    /**
     * Lista los cursos cuyos créditos están en un rango, con ambos extremos incluidos.
     *
     * @param minimo cantidad mínima de créditos
     * @param maximo cantidad máxima de créditos
     * @return cursos encontrados, uno por línea
     */
    public String obtenerCursosSegunCreditod(int minimo, int maximo) {
        String respuesta = "";
        for (Curso c : cursos) {
            if (c.getCreditos() >= minimo && c.getCreditos() <= maximo) {
                respuesta += c.toString() + "\n";
            }
        }
        return respuesta;
    }

    /**
     * Busca los cursos cuyo nombre contiene un texto, sin distinguir mayúsculas.
     *
     * @param parteNombre texto que se desea buscar
     * @return cursos encontrados, uno por línea
     */
    public String buscarCursosPorParteDelNombre(String parteNombre) {
        String respuesta = "";
        for (Curso c : cursos) {
            if (c.getNombre().toLowerCase().contains(parteNombre.toLowerCase())) {
                respuesta += c.toString() + "\n";
            }
        }
        return respuesta;
    }

    /**
     * Modifica el nombre y los créditos de un curso, sin cambiar su código.
     *
     * @param codigo código del curso que se desea modificar
     * @param nombre nuevo nombre del curso
     * @param creditos nueva cantidad de créditos
     * @return true si se modificó y false si el curso no existe
     */
    public boolean modificarCurso(String codigo, String nombre, int creditos) {
        Curso curso = buscarCurso(codigo);
        if (curso == null) {
            return false;
        }
        curso.setNombre(nombre);
        curso.setCreditos(creditos);
        return true;
    }

    public String mostrarCursos() {
        String respuesta = "";
        for (Curso c : cursos) {
            respuesta += c.toString() + "\n";
        }
        return respuesta;
    }
}
