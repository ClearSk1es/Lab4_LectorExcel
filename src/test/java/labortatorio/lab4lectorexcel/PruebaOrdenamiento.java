package labortatorio.lab4lectorexcel;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Prueba de Selection Sort con los tres criterios de ComparadoresAlumno.
 *
 * @author Ander
 */
public class PruebaOrdenamiento {

    public static void main(String[] args) {
        List<Alumno> datos = List.of(
                new Alumno("2023003", "Jose", "Hernandez", 20, "Ingenieria en Sistemas", 7.8, 2024),
                new Alumno("2023001", "Carlos", "Martinez", 21, "Ingenieria en Sistemas", 8.75, 2023),
                new Alumno("2023002", "Maria", "Lopez", 22, "Ingenieria Industrial", 9.25, 2022),
                new Alumno("2023004", "Ana", "Garcia", 23, "Administracion de Empresas", 8.9, 2021),
                new Alumno("2023005", "Beatriz", "Lopez", 19, "Ingenieria Electrica", 8.9, 2025));

        probar("Carnet ascendente", datos, ComparadoresAlumno.POR_CARNET);
        probar("Apellido ascendente", datos, ComparadoresAlumno.POR_APELLIDO);
        probar("Promedio descendente", datos, ComparadoresAlumno.POR_PROMEDIO_DESC);
        probar("Lista vacia", List.of(), ComparadoresAlumno.POR_CARNET);
        probar("Un solo alumno", datos.subList(0, 1), ComparadoresAlumno.POR_CARNET);
    }

    private static void probar(String titulo, List<Alumno> original, Comparator<Alumno> comparador) {
        ArrayList<Alumno> obtenido = new ArrayList<>(original);
        Ordenamiento.seleccion(obtenido, comparador);

        boolean correcto = obtenido.size() == original.size() && obtenido.containsAll(original);
        for (int i = 1; i < obtenido.size(); i++) {
            correcto &= comparador.compare(obtenido.get(i - 1), obtenido.get(i)) <= 0;
        }

        System.out.println("=== " + titulo + ": " + (correcto ? "OK" : "FALLO") + " ===");
        obtenido.forEach(System.out::println);
        System.out.println();
    }
}
