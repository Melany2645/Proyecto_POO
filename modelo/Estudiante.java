package modelo;

public class Estudiante {
    private String nombre;
    private String carne;
    private String correo;

    public Estudiante() {

    }

    public Estudiante(String nombre, String carne, String correo) {
        this.nombre = nombre;
        this.carne = carne;
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCarne() {
        return carne;
    }

    public void setCarne(String carne) {
        this.carne = carne;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    @Override
    public String toString() {
        return "Estudiante " +
                "nombre ='" + nombre + '\'' +
                ", carne ='" + carne + '\'' +
                ", correo ='" + correo + '\''
                ;
    }
}
