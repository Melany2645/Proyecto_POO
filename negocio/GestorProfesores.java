package negocio;

import modelo.GradoAcademico;
import modelo.Profesor;
import java.util.ArrayList;

public class GestorProfesores {
    ArrayList<Profesor> profesores;

    public GestorProfesores() {
        this.profesores = new ArrayList<>();
    }

    public String buscarProfesorPorId(int id) {
        for (Profesor profesor : profesores) {
            if (profesor.getId() == id) {
                return profesor.toString();
            }
        }
        return null;
    }

    public String listarProfesoresPorGradoAcademico(GradoAcademico gradoAcademico) {
        StringBuilder resultado = new StringBuilder();
        for (Profesor profesor : profesores) {
            if (profesor.getGradoAcademico() == gradoAcademico) {
                resultado.append(profesor.toString()).append("\n");
            }
        }
        return resultado.toString();
    }
}