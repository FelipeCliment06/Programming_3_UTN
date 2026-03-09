package Vista;

import Controlador.Excepciones.MascotaNoExistEx;
import Controlador.Excepciones.TurnoNoValidoEx;
import Controlador.Excepciones.VeterinarioNoExistEx;
import Controlador.Implementaciones.DuenioController;
import Controlador.Implementaciones.MascotaController;
import Controlador.Implementaciones.TurnoController;
import Controlador.Implementaciones.VeterinarioController;

import Modelo.Implementaciones.Estado;
import Modelo.Implementaciones.Turno;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Menu {
    private  TurnoController turnoController ;
    private  MascotaController mascotaController;
    private  DuenioController duenioController;
    private  VeterinarioController veterinarioController;



    public Menu() {
        this.turnoController = new TurnoController();
        this.mascotaController = new MascotaController();
        this.duenioController = new DuenioController();
        this.veterinarioController = new VeterinarioController();
    }

    private final Scanner sc = new Scanner(System.in);

    public void menu() {
        int opcion;
        do {
            System.out.println("\n  MENÚ ");
            System.out.println("1. Registrar turno");
            System.out.println("2. Finalizar turno");
            System.out.println("3. Listar turnos X mascota");
            System.out.println("4. Listar veterinarios X especialidad");
            System.out.println("5. Consultar turno X estado");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {

                case 1 -> RegistrarTurno();
                case 2 ->finalizarTurno();
                case 3 ->listarTXM();
                case 4 ->verVXesp();
                case 5 ->turnosXest();
                case 0 -> System.out.println("Cerrando aplicación...");
                default -> System.out.println("Opción no válida.");
            }
            if(opcion!=0) {
                System.out.println("");
                System.out.println("Precione cualquier tecla para continuar...");
                sc.nextLine();
            }
        } while (opcion != 0);
        sc.close();
    }


    public void RegistrarTurno(){
        System.out.println("ingrese el id de la mascota: ");
        int id_mascota=sc.nextInt();
        sc.nextLine();
        System.out.println("ingrese el id del veterinario: ");
        int id_veterinario= sc.nextInt();
        sc.nextLine();
        System.out.println("ingrese la fecha y hora deseada yyyy-MM-dd HH:mm:ss");
        String fecha= sc.nextLine();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime fecha_hora= LocalDateTime.parse(fecha,formatter);
        Turno t=new Turno(id_mascota,id_veterinario,fecha_hora);
        try {
            turnoController.registrarTurno(t);
        } catch (VeterinarioNoExistEx ex) {
            System.out.println(ex.getMessage());
        } catch (MascotaNoExistEx ex) {
            System.out.println(ex.getMessage());
        } catch (TurnoNoValidoEx ex) {
            System.out.println(ex.getMessage());
        }

    }

    public void finalizarTurno(){
        System.out.println("ingrese el id del turno: ");
        int id_t=sc.nextInt();
        sc.nextLine();
        turnoController.finalizarTurno(id_t);
    }


    public void listarTXM(){
        System.out.println("ingrese el ide de la mascota: ");
        int id= sc.nextInt();
        sc.nextLine();
        turnoController.listarTxM(id);
    }

    public void verVXesp(){
        System.out.println("ingrese la especialidad de desee: ");
        String esp= sc.nextLine();
        veterinarioController.vetenarioXespe(esp);

    }

    public void turnosXest(){
        System.out.println("ingrese el estado deseado");
        String est= sc.nextLine();
        Estado e= Estado.valueOf(est);
        turnoController.listarXestado(e);
    }





}
