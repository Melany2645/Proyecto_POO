package vista;

import negocio.Controlador;

public class Aplicacion {
    public static void main(String[] args) {

        Controlador controlador = new Controlador();
        
        controlador.agregarCurso("POO", "IC2101", 3);
        controlador.agregarCurso("Estructuras", "IC4102", 4);
        controlador.agregarCurso("Bases2", "IC3103", 3);

        controlador.agregarCurso("Bases2", "IC3103", 3);

        System.out.println(controlador.mostrarCursos());

        System.out.println(controlador.obtenerCursosSegunCreditos(3));

        System.out.println(controlador.buscarCurso("IC2101"));

    }
    
}
