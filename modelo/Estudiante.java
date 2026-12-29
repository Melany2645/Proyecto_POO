package modelo;

public class Estudiante {
    private String nombre;
    private String carne;
    private String carrera;

    public Estudiante() {

    }

    public Estudiante(String nombre, String carne, String carrera) {
        this.nombre = nombre;
        this.carne = carne;
        this.carrera = carrera;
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

    public String toString() {
        return "Estudiante " +
                "nombre ='" + nombre + '|' +
                ", carne ='" + carne + '|' +
                ", carrera ='" + carrera + '\''
                ;
    }
}
