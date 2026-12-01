/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto_final;

/**
 *
 * @author jhona
 */

import java.util.Scanner;

public class ProyectoFinal {

    static final int MAX_ESTUDIANTES = 50; //número maimo de etudiantes

    // arreglos para guardar información
    static String[] codigos = new String[MAX_ESTUDIANTES];
    static String[] nombres = new String[MAX_ESTUDIANTES];
    static int[] edades = new int[MAX_ESTUDIANTES];
    static String[] programas = new String[MAX_ESTUDIANTES];
    static int[] numAsignaturas = new int[MAX_ESTUDIANTES];
    static int total = 0;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu(); // mostrar menu de opciones 
            opcion = leerEntero("Seleccione una opción: "); // Lee la opcion que escriba el usuario y redirige 
            switch (opcion) {
                case 1 -> registrarEstudiante();
                case 2 -> consultarEstudiantes();
                case 3, 4, 5, 6, 7 -> System.out.println("Opción disponible en la próxima entrega.");
                case 8 ->      System.out.println("Hasta pronto.");
                default -> System.out.println("Opción inválida.");
            }
        } 
        while (opcion != 8); // seguira mostrando el menú mientras no se seleccione la opcion salir (8)
    }

    static void mostrarMenu() {
        System.out.println("\n=== SISTEMA DE REGISTRO ACADÉMICO ===");
        System.out.println("1. Registrar estudiante");
        System.out.println("2. Consultar estudiantes");
        System.out.println("3. Registrar calificaciones");
        System.out.println("4. Calcular promedio académico");
        System.out.println("5. Mostrar estudiantes aprobados y reprobados");
        System.out.println("6. Buscar estudiante");
        System.out.println("7. Mostrar estadísticas del grupo");
        System.out.println("8. Salir");
    }
             // seleccionar la opcion 1 te lleva acá
    static void registrarEstudiante() {
        if (total >= MAX_ESTUDIANTES) // verifica si ya esta el maxiomo de estudiantes ingresados 
        {   
            System.out.println("No hay espacio para más estudiantes."); 
            return;
        }
        System.out.print("Código: ");
        codigos[total] = sc.nextLine().trim();
        System.out.print("Nombre completo: ");
        nombres[total] = sc.nextLine().trim();
        edades[total] = leerEntero("Edad: ");
        System.out.print("Programa académico: ");
        programas[total] = sc.nextLine().trim();
        numAsignaturas[total] = leerEntero("Número de asignaturas: ");
        total++;
        System.out.println("Estudiante registrado.");
    }

    static void consultarEstudiantes() {
        if (total == 0) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }
        for (int i = 0; i < total; i++) {
            System.out.println("\nCódigo: " + codigos[i]);
            System.out.println("Nombre: " + nombres[i]);
            System.out.println("Edad: " + edades[i]);
            System.out.println("Programa: " + programas[i]);
            System.out.println("Asignaturas: " + numAsignaturas[i]);
        }
    }

    static int leerEntero(String mensaje) // se usa para el el programa detecte cuando se pide un entero especificamente.
    {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim()); // Lee, si es valido termina el while 
            } 
            catch (NumberFormatException e) // Si no es valido, detiene en sistema y pide ingresar el número otra vez.
            {
                System.out.println("Ingrese un número entero válido.");
            }
        }
    }
}