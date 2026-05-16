package ui;

import dao.AlumnoDAO;
import dao.AlumnoDAOImpl;

import java.util.List;
import java.util.Scanner;

public class MenuApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AlumnoDAO alumnoDAO = new AlumnoDAOImpl();
        int opcion;

        do {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Ingreso de Alumnos");
            System.out.println("2. Buscar Alumno por Carnet");
            System.out.println("3. Listar Alumnos por Sección");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1:
                    ingresarAlumno(sc, alumnoDAO);
                    break;
                case 2:
                    buscarAlumno(sc, alumnoDAO);
                    break;
                case 3:
                    listarPorSeccion(sc, alumnoDAO);
                    break;
                case 4:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 4);

        sc.close();
    }

    private static void ingresarAlumno(Scanner sc, AlumnoDAO alumnoDAO) {
        System.out.println("\n--- Ingreso de Alumno ---");

        System.out.print("Carnet: ");
        String carnet = sc.nextLine();

        System.out.print("Nombres: ");
        String nombres = sc.nextLine();

        System.out.print("Apellidos: ");
        String apellidos = sc.nextLine();

        System.out.print("Edad: ");
        int edad = Integer.parseInt(sc.nextLine());

        System.out.print("Sección ID: ");
        int seccionId = Integer.parseInt(sc.nextLine());

        model.AlumnoGUI alumno = new model.AlumnoGUI(carnet, nombres, apellidos, edad, seccionId);
        alumnoDAO.insertar(alumno);
        System.out.println("Alumno ingresado correctamente.");
    }

    private static void buscarAlumno(Scanner sc, AlumnoDAO alumnoDAO) {
        System.out.println("\n--- Buscar Alumno ---");
        System.out.print("Ingrese carnet: ");
        String carnet = sc.nextLine();

        model.AlumnoGUI alumno = alumnoDAO.buscarPorCarnet(carnet);
        if (alumno != null) {
            System.out.println("Alumno encontrado:");
            System.out.println(alumno);
        } else {
            System.out.println("Alumno no encontrado.");
        }
    }

    private static void listarPorSeccion(Scanner sc, AlumnoDAO alumnoDAO) {
        System.out.println("\n--- Listar Alumnos por Sección ---");
        System.out.print("Ingrese Sección ID: ");
        int seccionId = Integer.parseInt(sc.nextLine());

        List<model.AlumnoGUI> alumnos = alumnoDAO.listarPorSeccion(seccionId);
        if (alumnos.isEmpty()) {
            System.out.println("No hay alumnos en esta sección.");
        } else {
            for (model.AlumnoGUI a : alumnos) {
                System.out.println(a);
            }
        }
    }
}