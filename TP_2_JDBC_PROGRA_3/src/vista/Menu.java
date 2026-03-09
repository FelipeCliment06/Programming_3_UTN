package vista;

import controlador.Implementaciones.AlumnoController;
import controlador.Implementaciones.DireccionesController;

import java.util.Scanner;

public class Menu {
    private final AlumnoController alumnoController = new AlumnoController();
    private final DireccionesController direccionController = new DireccionesController();
    private final Scanner sc = new Scanner(System.in);

    public void menu() {
        int opcion;
        do {
            System.out.println("\n📚 MENÚ - GESTIÓN DE ALUMNOS");
            System.out.println("1. Crear alumno");
            System.out.println("2. Crear dirección");
            System.out.println("3. Listar alumnos");
            System.out.println("4. Listar direcciones");
            System.out.println("5. Ver direcciones por alumno");
            System.out.println("6. Actualizar edad de alumno");
            System.out.println("7. Eliminar alumno");
            System.out.println("8. Eliminar dirección");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1 -> crearAlumno();
                case 2 -> crearDireccion();
                case 3 -> alumnoController.mostrarAlumnos();
                case 4 -> direccionController.mostrarDirecciones();
                case 5 -> verDireccionesPorAlumno();
                case 6 -> actualizarEdadAlumno();
                case 7 -> eliminarAlumno();
                case 8 -> eliminarDireccion();
                case 0 -> System.out.println("👋 Cerrando aplicación...");
                default -> System.out.println("❌ Opción no válida.");
            }
            if(opcion!=0) {
                System.out.println("");
                System.out.println("Precione cualquier tecla para continuar...");
                sc.nextLine();
            }
        } while (opcion != 0);
        sc.close();
    }

    private void crearAlumno() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Apellido: ");
        String apellido = sc.nextLine();
        System.out.print("Edad: ");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        alumnoController.crearAlumno(nombre, apellido, edad, email);
    }

    private void crearDireccion() {
        System.out.print("Calle: ");
        String calle = sc.nextLine();
        System.out.print("Altura: ");
        int altura = sc.nextInt();
        System.out.print("ID Alumno: ");
        int idAlumno = sc.nextInt();
        sc.nextLine();
        direccionController.crearDireccion(calle, altura, idAlumno);
    }

    private void verDireccionesPorAlumno() {
        System.out.print("ID Alumno: ");
        int id = sc.nextInt();
        sc.nextLine();
        direccionController.mostraDirecXAlumno(id);
    }

    private void actualizarEdadAlumno() {
        System.out.print("ID Alumno: ");
        int id = sc.nextInt();
        System.out.print("Nueva edad: ");
        int edad = sc.nextInt();
        sc.nextLine();
        alumnoController.actualizarEdad(id, edad);
    }

    private void eliminarAlumno() {
        System.out.print("ID Alumno a eliminar: ");
        int id = sc.nextInt();
        sc.nextLine();
        alumnoController.eliminarAlumno(id);
    }

    private void eliminarDireccion() {
        System.out.print("ID Dirección a eliminar: ");
        int id = sc.nextInt();
        sc.nextLine();
        direccionController.eliminarDireccion(id);
    }
}

