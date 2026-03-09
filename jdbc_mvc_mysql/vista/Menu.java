package vista;

import controlador.UserController;
import modelo.User;

import java.util.List;
import java.util.Scanner;

// Vista de consola con menú interactivo
public class Menu {
    private final UserController controller;
    private final Scanner scanner;

    public Menu() {
        controller = new UserController();
        scanner = new Scanner(System.in);
    }

    public void mostrar() {
        int opcion;
        do {
            System.out.println("\n--- MENÚ USUARIOS ---");
            System.out.println("1. Agregar usuario");
            System.out.println("2. Listar usuarios");
            System.out.println("3. Actualizar usuario");
            System.out.println("4. Eliminar usuario");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // limpia el buffer del scanner

            switch (opcion) {
                case 1 -> agregar();
                case 2 -> listar();
                case 3 -> actualizar();
                case 4 -> eliminar();
                case 0 -> System.out.println("¡Chau!");
                default -> System.out.println("Opción inválida");
            }
        } while (opcion != 0);
    }

    private void agregar() {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        controller.agregarUsuario(nombre);
    }

    private void listar() {
        List<User> usuarios = controller.listarUsuarios();
        usuarios.forEach(System.out::println);
    }

    private void actualizar() {
        System.out.print("ID a modificar: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Nuevo nombre: ");
        String nombre = scanner.nextLine();
        controller.actualizarUsuario(id, nombre);
    }

    private void eliminar() {
        System.out.print("ID a eliminar: ");
        int id = scanner.nextInt();
        controller.eliminarUsuario(id);
    }
}