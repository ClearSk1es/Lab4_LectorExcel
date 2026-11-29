package labortatorio.lab4lectorexcel;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Ordenamiento por selección (Selection Sort) implementado manualmente.
 *
 * @author Ander
 */
public class Ordenamiento {

    private Ordenamiento() {
        // clase de utilidad, no se instancia
    }

    /**
     * Ordena la lista recibida (la modifica) según el comparador.
     *
     * En cada pasada busca el elemento que va primero entre los que faltan
     * por ordenar y lo intercambia con el de la posición actual.
     * Complejidad: O(n^2) comparaciones y como máximo n - 1 intercambios.
     *
     * @param alumnos    colección de estudiantes a ordenar
     * @param comparador criterio de comparación
     */
    public static void seleccion(List<Alumno> alumnos, Comparator<Alumno> comparador) {
        int n = alumnos.size();

        for (int i = 0; i < n - 1; i++) {
            int posicionMenor = i;

            for (int j = i + 1; j < n; j++) {
                if (comparador.compare(alumnos.get(j), alumnos.get(posicionMenor)) < 0) {
                    posicionMenor = j;
                }
            }

            if (posicionMenor != i) {
                Collections.swap(alumnos, i, posicionMenor);
            }
        }
    }
}
