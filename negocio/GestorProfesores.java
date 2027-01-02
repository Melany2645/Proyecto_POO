package negocio;

import modelo.GradoAcademico;
import modelo.Profesor;
import java.util.ArrayList;

public class GestorProfesores {
    ArrayList<Profesor> profesores;

    public GestorProfesores() {
        this.profesores = new ArrayList<>();
    }

    /**
     * Registra un profesor si su identificación es única y su correo es válido.
     *
     * @param nuevo profesor que se desea registrar
     * @return true si se registró y false en caso contrario
     */
    public boolean registrarProfesor(Profesor nuevo) {
        if (!ValidadorCorreo.esValido(nuevo.getCorreo())) {
            return false;
        }
        for (Profesor profesor : profesores) {
            if (profesor.getId() == nuevo.getId()) {
                return false;
            }
        }
        profesores.add(nuevo);
        return true;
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