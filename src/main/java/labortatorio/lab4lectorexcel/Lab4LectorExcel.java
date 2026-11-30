/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package labortatorio.lab4lectorexcel;

import java.util.Scanner;
/**
 *
 * @author marck
 */
public class Lab4LectorExcel {
    private static final String ARCHIVO_POR_DEFECTO = "Alumnos.xlsx";

    public static void main(String[] args) {
        GestionAlumnos gestion = new GestionAlumnos();
        Scanner teclado = new Scanner(System.in);
        int opcion;

        do {
            mostrarMenu();
            opcion = leerOpcion(teclado);

            switch (opcion) {
                case 1:
                    importar(gestion, teclado);
                    break;
                case 2:
                    if (hayDatos(gestion)) {
                        gestion.mostrar();
                    }
                    break;
                case 3:
                    if (hayDatos(gestion)) {
                        gestion.ordenar(ComparadoresAlumno.POR_CARNET);
                        System.out.println("\nOrdenado por carnet (ascendente):");
                        gestion.mostrar();
                    }
                    break;
                case 4:
                    if (hayDatos(gestion)) {
                        gestion.ordenar(ComparadoresAlumno.POR_APELLIDO);
                        System.out.println("\nOrdenado por apellido (ascendente):");
                        gestion.mostrar();
                    }
                    break;
                case 5:
                    if (hayDatos(gestion)) {
                        gestion.ordenar(ComparadoresAlumno.POR_PROMEDIO_DESC);
                        System.out.println("\nOrdenado por promedio (descendente):");
                        gestion.mostrar();
                    }
                    break;
                case 6:
                    System.out.println("Saliendo del programa...hasta luego.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 6);

        teclado.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n===== GESTION DE ALUMNOS =====");
        System.out.println("1. Importar estudiantes desde Excel");
        System.out.println("2. Mostrar estudiantes importados");
        System.out.println("3. Ordenar por carnet (ascendente)");
        System.out.println("4. Ordenar por apellido (ascendente)");
        System.out.println("5. Ordenar por promedio (descendente)");
        System.out.println("6. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    /** Lee la opcion como texto para que escribir letras no cierre el programa. */
    private static int leerOpcion(Scanner teclado) {
        if (!teclado.hasNextLine()) {
            return 6; // fin de la entrada: salir
        }
        String linea = teclado.nextLine().trim();
        try {
            return Integer.parseInt(linea);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void importar(GestionAlumnos gestion, Scanner teclado) {
        System.out.print("Ruta del archivo (Enter para usar " + ARCHIVO_POR_DEFECTO + "): ");
        String ruta = teclado.nextLine().trim();
        if (ruta.isEmpty()) {
            ruta = ARCHIVO_POR_DEFECTO;
        }
        int total = gestion.importar(ruta);
        if (total > 0) {
            System.out.println("Se importaron " + total + " alumnos correctamente.");
        } else {
            System.out.println("No se importo ningun alumno. Revise la ruta y el contenido del archivo.");
        }
    }

    private static boolean hayDatos(GestionAlumnos gestion) {
        if (gestion.estaVacia()) {
            System.out.println("Primero debe importar los estudiantes (opcion 1).");
            return false;
        }
        return true;
    }
}
