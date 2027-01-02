package vista;

import java.util.NoSuchElementException;
import java.util.Scanner;
import modelo.GradoAcademico;
import negocio.Controlador;

/**
 * Consola del catálogo de cursos, estudiantes y profesores.
 */
public class Aplicacion {
    private static final Scanner teclado = new Scanner(System.in);
    private static final Controlador controlador = new Controlador();

    public static void main(String[] args) {
        controlador.cargarDatosIniciales();

        try {
            menuPrincipal();
        } catch (NoSuchElementException e) {
            // La entrada se cerró antes de elegir la opción Salir
            System.out.println("\nEntrada finalizada.");
        }
    }

    // Menús

    private static void menuPrincipal() {
        int opcion;

        do {
            System.out.println("\n----- MENÚ PRINCIPAL -----");
            System.out.println("1. Cursos");
            System.out.println("2. Estudiantes");
            System.out.println("3. Profesores");
            System.out.println("0. Salir");
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    menuCursos();
                    break;
                case 2:
                    menuEstudiantes();
                    break;
                case 3:
                    menuProfesores();
                    break;
                case 0:
                    System.out.println("Fin del programa.");
                    break;
                default:
                    System.out.println("Opción inválida.");
                    break;
            }
        } while (opcion != 0);
    }

    private static void menuCursos() {
        int opcion;

        do {
            System.out.println("\n----- CURSOS -----");
            System.out.println("1. Registrar");
            System.out.println("2. Modificar nombre y créditos");
            System.out.println("3. Buscar por código");
            System.out.println("4. Buscar por parte del nombre");
            System.out.println("5. Listar por cantidad exacta de créditos");
            System.out.println("6. Listar por rango de créditos");
            System.out.println("7. Eliminar");
            System.out.println("8. Listar todos");
            System.out.println("0. Volver");
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    registrarCurso();
                    break;
                case 2:
                    modificarCurso();
                    break;
                case 3:
                    mostrarResultado(controlador.buscarCurso(leerTexto("Ingrese el código: ")));
                    break;
                case 4:
                    mostrarResultado(controlador.buscarCursosPorParteDelNombre(
                            leerTexto("Ingrese parte del nombre: ")));
                    break;
                case 5:
                    mostrarResultado(controlador.obtenerCursosSegunCreditos(
                            leerNoNegativo("Ingrese los créditos: ")));
                    break;
                case 6:
                    listarCursosPorRango();
                    break;
                case 7:
                    if (controlador.eliminarCurso(leerTexto("Ingrese el código: "))) {
                        System.out.println("Curso eliminado.");
                    } else {
                        System.out.println("Error: no existe un curso con ese código.");
                    }
                    break;
                case 8:
                    mostrarResultado(controlador.mostrarCursos());
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción inválida.");
                    break;
            }
        } while (opcion != 0);
    }

    private static void menuEstudiantes() {
        int opcion;

        do {
            System.out.println("\n----- ESTUDIANTES -----");
            System.out.println("1. Registrar");
            System.out.println("2. Buscar por carné");
            System.out.println("3. Buscar por parte del nombre");
            System.out.println("4. Cambiar correo");
            System.out.println("5. Eliminar");
            System.out.println("6. Listar todos");
            System.out.println("0. Volver");
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    registrarEstudiante();
                    break;
                case 2:
                    mostrarResultado(controlador.buscarEstudiantePorCarne(leerTexto("Ingrese el carné: ")));
                    break;
                case 3:
                    mostrarResultado(controlador.buscarEstudiantePorParteDelNombre(
                            leerTexto("Ingrese parte del nombre: ")));
                    break;
                case 4:
                    cambiarCorreo();
                    break;
                case 5:
                    if (controlador.eliminarEstudiante(leerTexto("Ingrese el carné: "))) {
                        System.out.println("Estudiante eliminado.");
                    } else {
                        System.out.println("Error: no existe un estudiante con ese carné.");
                    }
                    break;
                case 6:
                    mostrarResultado(controlador.listarEstudiantes());
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción inválida.");
                    break;
            }
        } while (opcion != 0);
    }

    private static void menuProfesores() {
        int opcion;

        do {
            System.out.println("\n----- PROFESORES -----");
            System.out.println("1. Registrar");
            System.out.println("2. Buscar por identificación");
            System.out.println("3. Listar por grado académico");
            System.out.println("0. Volver");
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    registrarProfesor();
                    break;
                case 2:
                    mostrarResultado(controlador.buscarProfesorPorId(
                            leerNoNegativo("Ingrese la identificación: ")));
                    break;
                case 3:
                    mostrarResultado(controlador.listarProfesoresPorGradoAcademico(leerGrado()));
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción inválida.");
                    break;
            }
        } while (opcion != 0);
    }

    // Operaciones que solicitan varios datos

    private static void registrarCurso() {
        String codigo = leerTexto("Ingrese el código: ");
        String nombre = leerTexto("Ingrese el nombre: ");
        int creditos = leerNoNegativo("Ingrese los créditos: ");

        if (controlador.agregarCurso(nombre, codigo, creditos)) {
            System.out.println("Curso registrado.");
        } else {
            System.out.println("Error: ya existe un curso con ese código.");
        }
    }

    private static void modificarCurso() {
        String codigo = leerTexto("Ingrese el código: ");

        if (controlador.buscarCurso(codigo) == null) {
            System.out.println("Error: no existe un curso con ese código.");
            return;
        }

        String nombre = leerTexto("Ingrese el nuevo nombre: ");
        int creditos = leerNoNegativo("Ingrese los nuevos créditos: ");
        controlador.modificarCurso(codigo, nombre, creditos);
        System.out.println("Curso modificado.");
    }

    private static void listarCursosPorRango() {
        int minimo = leerNoNegativo("Ingrese el mínimo de créditos: ");
        int maximo = leerNoNegativo("Ingrese el máximo de créditos: ");

        if (minimo > maximo) {
            System.out.println("Error: el mínimo no puede ser mayor que el máximo.");
            return;
        }

        mostrarResultado(controlador.obtenerCursosSegunCreditos(minimo, maximo));
    }

    private static void registrarEstudiante() {
        String carne = leerTexto("Ingrese el carné: ");
        String nombre = leerTexto("Ingrese el nombre completo: ");
        String correo = leerTexto("Ingrese el correo: ");

        if (controlador.registrarEstudiante(nombre, carne, correo)) {
            System.out.println("Estudiante registrado.");
        } else if (controlador.buscarEstudiantePorCarne(carne) != null) {
            System.out.println("Error: ya existe un estudiante con ese carné.");
        } else {
            System.out.println("Error: el correo no tiene un formato válido.");
        }
    }

    private static void cambiarCorreo() {
        String carne = leerTexto("Ingrese el carné: ");

        if (controlador.buscarEstudiantePorCarne(carne) == null) {
            System.out.println("Error: no existe un estudiante con ese carné.");
            return;
        }

        if (controlador.modificarCorreoDeEstudiante(carne, leerTexto("Ingrese el nuevo correo: "))) {
            System.out.println("Correo actualizado.");
        } else {
            System.out.println("Error: correo inválido. Se conserva el anterior.");
        }
    }

    private static void registrarProfesor() {
        int id = leerNoNegativo("Ingrese la identificación: ");
        String nombre = leerTexto("Ingrese el nombre completo: ");
        String correo = leerTexto("Ingrese el correo: ");
        GradoAcademico grado = leerGrado();

        if (controlador.registrarProfesor(id, nombre, correo, grado)) {
            System.out.println("Profesor registrado.");
        } else if (controlador.buscarProfesorPorId(id) != null) {
            System.out.println("Error: ya existe un profesor con esa identificación.");
        } else {
            System.out.println("Error: el correo no tiene un formato válido.");
        }
    }

    // Métodos auxiliares de entrada y salida

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        String texto = teclado.nextLine().trim();

        while (texto.isEmpty()) {
            System.out.println("El dato no puede quedar vacío.");
            System.out.print(mensaje);
            texto = teclado.nextLine().trim();
        }

        return texto;
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(leerTexto(mensaje));
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número entero.");
            }
        }
    }

    private static int leerNoNegativo(String mensaje) {
        int numero = leerEntero(mensaje);

        while (numero < 0) {
            System.out.println("El número no puede ser negativo.");
            numero = leerEntero(mensaje);
        }

        return numero;
    }

    private static GradoAcademico leerGrado() {
        GradoAcademico[] grados = GradoAcademico.values();

        for (int i = 0; i < grados.length; i++) {
            System.out.println((i + 1) + ". " + grados[i]);
        }

        int opcion = leerEntero("Seleccione el grado académico: ");

        while (opcion < 1 || opcion > grados.length) {
            System.out.println("Opción inválida.");
            opcion = leerEntero("Seleccione el grado académico: ");
        }

        return grados[opcion - 1];
    }

    private static void mostrarResultado(Object resultado) {
        if (resultado == null || resultado.toString().isEmpty()) {
            System.out.println("No se encontraron resultados.");
        } else {
            System.out.println(resultado.toString().trim());
        }
    }
}
