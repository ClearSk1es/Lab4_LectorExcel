/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package labortatorio.lab4lectorexcel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
/**
 *
 * @author marck
 */
public class Lab4LectorExcel {
    // PRUEBA DE FUNCIONAMIENTO DE COMPARADORES
    public static void main(String[] args) {
        ArrayList<Alumno> lista = new ArrayList<>();
        lista.add(new Alumno("2023003", "Jose", "Hernandez", 20, "Ingenieria en Sistemas", 7.8, 2024));
        lista.add(new Alumno("2023001", "Carlos", "Martinez", 21, "Ingenieria en Sistemas", 8.75, 2023));
        lista.add(new Alumno("2023002", "Maria", "Lopez", 22, "Ingenieria Industrial", 9.25, 2022));
        lista.add(new Alumno("2023004", "Ana", "Garcia", 23, "Administracion de Empresas", 8.9, 2021));
        // apellido repetido a proposito para probar el desempate por nombre
        lista.add(new Alumno("2023005", "Beatriz", "Lopez", 19, "Ingenieria Electrica", 8.9, 2025));

        probar("Carnet ascendente", lista, ComparadoresAlumno.POR_CARNET); //Forma de uso: ComparadoresAlumno.POR_CARNET
        probar("Apellido ascendente", lista, ComparadoresAlumno.POR_APELLIDO);
        probar("Promedio descendente", lista, ComparadoresAlumno.POR_PROMEDIO_DESC);
    }

    private static void probar(String titulo, ArrayList<Alumno> original, Comparator<Alumno> comparador) {
        ArrayList<Alumno> copia = new ArrayList<>(original);
        Collections.sort(copia, comparador);

        System.out.println("=== " + titulo + " ===");
        for (Alumno a : copia) {
            System.out.println(a);
        }
        System.out.println();
    }
}
