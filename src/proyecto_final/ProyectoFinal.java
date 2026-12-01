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
    static final int MAX_ASIGNATURAS = 20; // Límite de materias por estudiante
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

    // Matriz de notas por estudiante [fila = estudiante][columna = asignatura]
    static double[][] calificaciones = new double[MAX_ESTUDIANTES][MAX_ASIGNATURAS];
    static boolean[] notasRegistradas = new boolean[MAX_ESTUDIANTES];

    // Arreglo alimentado por Lina (opción 4) y consumido por Sebas (5) y Jhona (7)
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
                case 3 -> registrarCalificaciones();        // [Lina] Opción 3
                case 4 -> calcularPromedioAcademico();      // [Lina] Opción 4
                case 5 -> mostrarAprobadosYReprobados();    // [Sebas] Opción 5
                case 6 -> buscarEstudiante();                 // [Sebas] Opción 6
                case 7 -> mostrarEstadisticasGrupo();       // [Jhona] Opción 7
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

        int asignaturas = leerEntero("Número de asignaturas (1 a " + MAX_ASIGNATURAS + "): ");
        while (asignaturas < 1 || asignaturas > MAX_ASIGNATURAS) {
            System.out.println("Cantidad inválida. Debe estar entre 1 y " + MAX_ASIGNATURAS + ".");
            asignaturas = leerEntero("Número de asignaturas: ");
        }
        numAsignaturas[total] = asignaturas;
        notasRegistradas[total] = false;
        promedios[total] = 0.0;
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
    // OPCIÓN 3 - REGISTRAR CALIFICACIONES (LINA)
    // =========================================================================
    /**
     * Busca al estudiante por código y solicita las notas de cada una de sus
     * asignaturas (en escala de 0.0 a 5.0), guardándolas en la matriz.
     */
    static void registrarCalificaciones() {
        if (total == 0) {
            System.out.println("No hay estudiantes registrados para ingresar notas.");
            return;
        }

        System.out.print("Ingrese el código del estudiante: ");
        String codigoBuscado = sc.nextLine().trim();
        int indice = buscarIndicePorCodigo(codigoBuscado);

        if (indice == -1) {
            System.out.println("No se encontró ningún estudiante con el código \"" + codigoBuscado + "\".");
            return;
        }

        System.out.println("\nRegistrando " + numAsignaturas[indice] + " calificación(es) para: " + nombres[indice]);
        for (int j = 0; j < numAsignaturas[indice]; j++) {
            double nota = leerNota("Ingrese la nota de la asignatura #" + (j + 1) + " (0.0 a 5.0): ");
            calificaciones[indice][j] = nota;
        }

        notasRegistradas[indice] = true;
        System.out.println("Calificaciones registradas correctamente para " + nombres[indice] + ".");
    }

    // =========================================================================
    // OPCIÓN 4 - CALCULAR PROMEDIO ACADÉMICO (LINA)
    // =========================================================================
    /**
     * Calcula el promedio aritmético de las notas registradas de un estudiante
     * (o de todos los que tengan notas) y lo almacena en el arreglo promedios[].
     */
    static void calcularPromedioAcademico() {
        if (total == 0) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }

        System.out.println("\n=== CALCULAR PROMEDIO ACADÉMICO ===");
        System.out.println("1. Calcular promedio de un estudiante por código");
        System.out.println("2. Calcular promedio de todos los estudiantes con notas");
        int opcionCalculo = leerEntero("Seleccione una opción: ");

        if (opcionCalculo == 1) {
            System.out.print("Ingrese el código del estudiante: ");
            String codigoBuscado = sc.nextLine().trim();
            int indice = buscarIndicePorCodigo(codigoBuscado);

            if (indice == -1) {
                System.out.println("No se encontró ningún estudiante con ese código.");
                return;
            }
            if (!notasRegistradas[indice]) {
                System.out.println("El estudiante " + nombres[indice] + " aún no tiene calificaciones registradas (use la opción 3 primero).");
                return;
            }

            promedios[indice] = obtenerPromedioDeFila(indice);
            System.out.printf("El promedio académico de %s [%s] es: %.2f%n",
                    nombres[indice], codigos[indice], promedios[indice]);

        } else if (opcionCalculo == 2) {
            int calculados = 0;
            for (int i = 0; i < total; i++) {
                if (notasRegistradas[i]) {
                    promedios[i] = obtenerPromedioDeFila(i);
                    System.out.printf("- [%s] %s -> Promedio actualizado: %.2f%n",
                            codigos[i], nombres[i], promedios[i]);
                    calculados++;
                }
            }
            if (calculados == 0) {
                System.out.println("Ningún estudiante tiene calificaciones registradas todavía.");
            } else {
                System.out.println("Total de promedios calculados: " + calculados);
            }
        } else {
            System.out.println("Opción inválida.");
        }
    }

    /**
     * Suma las notas de la fila 'indice' desde 0 hasta numAsignaturas[indice]
     * y divide entre la cantidad de asignaturas.
     */
    static double obtenerPromedioDeFila(int indice) {
        double suma = 0.0;
        for (int j = 0; j < numAsignaturas[indice]; j++) {
            suma += calificaciones[indice][j];
        }
        return suma / numAsignaturas[indice];
    }

    /**
     * Busca la posición de un estudiante por su código. Retorna el índice (0..total-1)
     * o -1 si no existe.
     */
    static int buscarIndicePorCodigo(String codigoBuscado) {
        for (int i = 0; i < total; i++) {
            if (codigos[i] != null && codigos[i].equalsIgnoreCase(codigoBuscado)) {
                return i;
            }
        }
        return -1;
    }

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
            int indice = buscarIndicePorCodigo(codigoBuscado);

            if (indice != -1) {
                imprimirDetalleEstudiante(indice);
            } else {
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
    // OPCIÓN 7 (JHONA)
    // - Mostrar estadísticas del grupo (promedio general del grupo, estudiante
    //   con mayor/menor promedio y total de estudiantes registrados).
    // =========================================================================

    static void mostrarEstadisticasGrupo() {
        double suma = 0;
        int conNotas = 0, mayor = -1, menor = -1;

        for (int i = 0; i < total; i++) {
            if (!notasRegistradas[i]) continue; // salta a los que no tienen notas
            promedios[i] = obtenerPromedioDeFila(i);
            suma += promedios[i];
            conNotas++;
            if (mayor == -1 || promedios[i] > promedios[mayor]) mayor = i;
            if (menor == -1 || promedios[i] < promedios[menor]) menor = i;
        }

        System.out.println("\n=== ESTADÍSTICAS DEL GRUPO ===");
        System.out.println("Total de estudiantes: " + total + " (con notas: " + conNotas + ")");
        if (conNotas == 0) return;

        System.out.printf("Promedio general: %.2f%n", suma / conNotas);
        System.out.printf("Mayor promedio: %.2f -> %s%n", promedios[mayor], nombres[mayor]);
        System.out.printf("Menor promedio: %.2f -> %s%n", promedios[menor], nombres[menor]);
    }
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

    static double leerNota(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                double valor = Double.parseDouble(sc.nextLine().trim().replace(",", "."));
                if (valor >= 0.0 && valor <= 5.0) {
                    return valor;
                }
                System.out.println("La nota debe estar entre 0.0 y 5.0.");
            } catch (NumberFormatException e) {
                System.out.println("Ingrese una nota numérica válida (ej: 4.2).");
            }
        }
    }
}
