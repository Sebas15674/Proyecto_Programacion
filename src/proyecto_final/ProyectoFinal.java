/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto_final;

import java.util.Scanner;

/**
 * Sistema de Gestión Académica - Proyecto Final (Fundamentos de Programación).
 * Organizado con arreglos paralelos y métodos estáticos para facilitar el
 * trabajo en equipo en un solo archivo y la sustentación oral.
 *
 * @author jhona, sebas, lina
 */
public class ProyectoFinal {

    static final int MAX_ESTUDIANTES = 50; // Capacidad máxima del arreglo
    static final double NOTA_APROBACION = 3.0; // Umbral mínimo para aprobar

    // =========================================================================
    // ESTRUCTURAS DE DATOS (ARREGLOS PARALELOS)
    // Cada índice 'i' (desde 0 hasta total - 1) representa al mismo estudiante.
    // =========================================================================
    static String[] codigos = new String[MAX_ESTUDIANTES];
    static String[] nombres = new String[MAX_ESTUDIANTES];
    static int[] edades = new int[MAX_ESTUDIANTES];
    static String[] programas = new String[MAX_ESTUDIANTES];
    static int[] numAsignaturas = new int[MAX_ESTUDIANTES];

    // Arreglo preparado para las opciones 3 y 4 (Lina) y consumido en 5 y 7.
    // Si un estudiante aún no tiene promedio calculado, permanece en 0.0.
    static double[] promedios = new double[MAX_ESTUDIANTES];

    static int total = 0; // Cantidad actual de estudiantes registrados

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> registrarEstudiante();
                case 2 -> consultarEstudiantes();
                case 3 -> System.out.println("[Pendiente - Lina] Opción 3: Registrar calificaciones.");
                case 4 -> System.out.println("[Pendiente - Lina] Opción 4: Calcular promedio académico.");
                case 5 -> mostrarAprobadosYReprobados(); // [Sebas] Opción 5
                case 6 -> buscarEstudiante();              // [Sebas] Opción 6
                case 7 -> System.out.println("[Pendiente - Jhona] Opción 7: Mostrar estadísticas del grupo.");
                case 8 -> System.out.println("Hasta pronto.");
                default -> System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 8);
    }

    static void mostrarMenu() {
        System.out.println("\n=== SISTEMA DE GESTIÓN ACADÉMICA ===");
        System.out.println("1. Registrar estudiante");
        System.out.println("2. Consultar estudiantes");
        System.out.println("3. Registrar calificaciones");
        System.out.println("4. Calcular promedio académico");
        System.out.println("5. Mostrar estudiantes aprobados y reprobados");
        System.out.println("6. Buscar estudiante");
        System.out.println("7. Mostrar estadísticas del grupo");
        System.out.println("8. Salir");
    }

    // =========================================================================
    // OPCIONES 1 Y 2 - BASE INICIAL (JHONA)
    // =========================================================================
    static void registrarEstudiante() {
        if (total >= MAX_ESTUDIANTES) {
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
        promedios[total] = 0.0; // Se actualizará cuando registren/calculen notas
        total++;
        System.out.println("Estudiante registrado.");
    }

    static void consultarEstudiantes() {
        if (total == 0) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }
        for (int i = 0; i < total; i++) {
            System.out.println("\n--- Estudiante #" + (i + 1) + " ---");
            System.out.println("Código: " + codigos[i]);
            System.out.println("Nombre: " + nombres[i]);
            System.out.println("Edad: " + edades[i]);
            System.out.println("Programa: " + programas[i]);
            System.out.println("Asignaturas: " + numAsignaturas[i]);
            System.out.printf("Promedio: %.2f%n", promedios[i]);
        }
    }
    
    
    

    // =========================================================================
    // TODO [LINA]: OPCIONES 3 Y 4
    // - Opción 3: Registrar calificaciones por estudiante/asignatura.
    // - Opción 4: Calcular y guardar el promedio en promedios[i].
    // =========================================================================

    
    
    
    
    // =========================================================================
    // OPCIÓN 5 - MOSTRAR ESTUDIANTES APROBADOS Y REPROBADOS (SEBAS)
    // =========================================================================
    /**
     * Recorre los estudiantes registrados y clasifica según NOTA_APROBACION.
     * Usa contadores y un ciclo for sobre los arreglos paralelos.
     */
    static void mostrarAprobadosYReprobados() {
        if (total == 0) {
            System.out.println("No hay estudiantes registrados para evaluar.");
            return;
        }

        int aprobados = 0;
        int reprobados = 0;

        System.out.println("\n=== ESTUDIANTES APROBADOS (Promedio >= " + NOTA_APROBACION + ") ===");
        for (int i = 0; i < total; i++) {
            if (promedios[i] >= NOTA_APROBACION) {
                System.out.printf("- [%s] %s | Programa: %s | Promedio: %.2f%n",
                        codigos[i], nombres[i], programas[i], promedios[i]);
                aprobados++;
            }
        }
        if (aprobados == 0) {
            System.out.println("Ningún estudiante cumple con el criterio de aprobación.");
        }

        System.out.println("\n=== ESTUDIANTES REPROBADOS (Promedio < " + NOTA_APROBACION + ") ===");
        for (int i = 0; i < total; i++) {
            if (promedios[i] < NOTA_APROBACION) {
                System.out.printf("- [%s] %s | Programa: %s | Promedio: %.2f%n",
                        codigos[i], nombres[i], programas[i], promedios[i]);
                reprobados++;
            }
        }
        if (reprobados == 0) {
            System.out.println("Ningún estudiante está reprobado.");
        }

        System.out.println("\nResumen -> Aprobados: " + aprobados + " | Reprobados: " + reprobados);
    }

    // =========================================================================
    // OPCIÓN 6 - BUSCAR ESTUDIANTE (SEBAS)
    // =========================================================================
    /**
     * Realiza una búsqueda lineal por código (ignorando mayúsculas/minúsculas)
     * o por coincidencia parcial en el nombre para facilitar la consulta.
     */
    static void buscarEstudiante() {
        if (total == 0) {
            System.out.println("No hay estudiantes registrados para buscar.");
            return;
        }

        System.out.println("\n=== BUSCAR ESTUDIANTE ===");
        System.out.println("1. Buscar por código exacto");
        System.out.println("2. Buscar por nombre");
        int criterio = leerEntero("Seleccione criterio de búsqueda: ");

        if (criterio == 1) {
            System.out.print("Ingrese el código del estudiante: ");
            String codigoBuscado = sc.nextLine().trim();
            boolean encontrado = false;

            // Búsqueda lineal desde 0 hasta 'total' (no hasta MAX_ESTUDIANTES)
            for (int i = 0; i < total; i++) {
                if (codigos[i] != null && codigos[i].equalsIgnoreCase(codigoBuscado)) {
                    imprimirDetalleEstudiante(i);
                    encontrado = true;
                    break; // El código identifica a un estudiante; detenemos el ciclo
                }
            }

            if (!encontrado) {
                System.out.println("No se encontró ningún estudiante con el código \"" + codigoBuscado + "\".");
            }

        } else if (criterio == 2) {
            System.out.print("Ingrese el nombre o parte del nombre: ");
            String nombreBuscado = sc.nextLine().trim().toLowerCase();
            int coincidencias = 0;

            for (int i = 0; i < total; i++) {
                if (nombres[i] != null && nombres[i].toLowerCase().contains(nombreBuscado)) {
                    imprimirDetalleEstudiante(i);
                    coincidencias++;
                }
            }

            if (coincidencias == 0) {
                System.out.println("No se encontraron estudiantes que coincidan con \"" + nombreBuscado + "\".");
            } else {
                System.out.println("Total de coincidencias: " + coincidencias);
            }

        } else {
            System.out.println("Criterio de búsqueda inválido.");
        }
    }

    /**
     * Método auxiliar para imprimir los datos de un estudiante en el índice 'i'
     * sin repetir el mismo bloque de impresión.
     */
    static void imprimirDetalleEstudiante(int indice) {
        System.out.println("\n--- Información del Estudiante ---");
        System.out.println("Código: " + codigos[indice]);
        System.out.println("Nombre: " + nombres[indice]);
        System.out.println("Edad: " + edades[indice]);
        System.out.println("Programa académico: " + programas[indice]);
        System.out.println("Número de asignaturas: " + numAsignaturas[indice]);
        System.out.printf("Promedio actual: %.2f%n", promedios[indice]);
    }

    
    
    
    // =========================================================================
    // TODO [JHONA]: OPCIÓN 7
    // - Mostrar estadísticas del grupo (promedio general del grupo, estudiante
    //   con mayor/menor promedio y total de estudiantes registrados).
    // =========================================================================

    
    
    
    
    
    // =========================================================================
    // UTILIDADES DE ENTRADA
    // =========================================================================
    static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número entero válido.");
            }
        }
    }
}