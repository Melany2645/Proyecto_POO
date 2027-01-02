package negocio;

import modelo.Estudiante;
import java.util.ArrayList;

public class GestorEstudiantes {
    
    public ArrayList<Estudiante> estudiantes;

    public GestorEstudiantes() {
        this.estudiantes = new ArrayList<>();
    }

    public boolean registrarEstudiante(Estudiante estudiante) {
        if (!ValidadorCorreo.esValido(estudiante.getCorreo())) {
            return false;
        }
        for (Estudiante e : estudiantes) {
            if (e.getCarne().equals(estudiante.getCarne())) {
                return false;
            }
        }
        estudiantes.add(estudiante);
        return true;
    }

    public String buscarEstudiantePorCarne(String carne) {
        for (Estudiante e : estudiantes) {
            if (e.getCarne().equals(carne)) {
                return e.toString();
            }
        }
        return null;
    }

    public String buscarEstudiantePorParteDelNombre(String parteNombre) {
        StringBuilder resultado = new StringBuilder();
        for (Estudiante e : estudiantes) {
            if (e.getNombre().toLowerCase().contains(parteNombre.toLowerCase())) {
                resultado.append(e.toString()).append("\n");
            }
        }
        return resultado.toString();
    }

    public boolean modificarCorreoDeEstudiante(String carne, String nuevoCorreo) {
        if (!ValidadorCorreo.esValido(nuevoCorreo)) {
            return false;
        }
        for (Estudiante e : estudiantes) {
            if (e.getCarne().equals(carne)) {
                e.setCorreo(nuevoCorreo);
                return true;
            }
        }
        return false;
    }

    public boolean eliminarEstudiante(String carne) {
        for (Estudiante e : estudiantes) {
            if (e.getCarne().equals(carne)) {
                estudiantes.remove(e);
                return true;
            }
        }
        return false;
    }

    public String listarEstudiantes() {
        String resultado = "";
        for (Estudiante e : estudiantes) {
            resultado += e.toString() + "\n";
        }
        return resultado;
    }
}
