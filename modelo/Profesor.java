package modelo;

public class Profesor {
    int id;
    String nombre;
    String correo;
    GradoAcademico gradoAcademico;
    
    public Profesor() {
    }

    public Profesor(int id, String nombre, String correo, GradoAcademico gradoAcademico) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.gradoAcademico = gradoAcademico;
    }

    public String buscarProfesorPorId(int id) {
        if (this.id == id) {
            return this.toString();
        }
        return null;
    }

    public String listarProfesoresPorGradoAcademico(GradoAcademico gradoAcademico) {
        if (this.gradoAcademico == gradoAcademico) {
            return this.toString();
        }
        return null;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public GradoAcademico getGradoAcademico() {
        return gradoAcademico;
    }

    public void setGradoAcademico(GradoAcademico gradoAcademico) {
        this.gradoAcademico = gradoAcademico;
    }

    @Override
    public String toString() {
        return "Profesor{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", correo='" + correo + '\'' +
                ", gradoAcademico=" + gradoAcademico +
                '}';
    }
   
}
