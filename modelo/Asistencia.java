package modelo;

import java.time.LocalDate;

public class Asistencia {
    private LocalDate fecha;
    private TipoAsistencia estado;

    public Asistencia() {

    }  

    public Asistencia(LocalDate fecha, TipoAsistencia estado) {
        this.fecha = fecha;
        this.estado = estado;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public TipoAsistencia getEstado() {
        return estado;
    }

    public void setEstado(TipoAsistencia estado) {
        this.estado = estado;
    }

    public String toString() {
        return "Asistencia " +
                "fecha =" + fecha +
                ", estado =" + estado
                ;
    }
}
