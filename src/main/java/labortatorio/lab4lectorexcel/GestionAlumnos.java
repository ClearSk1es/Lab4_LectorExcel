/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labortatorio.lab4lectorexcel;


import java.util.ArrayList;
import java.util.Comparator;

/**
 *
 * @author marck
 */
public class GestionAlumnos {
    
    private final ArrayList<Alumno> alumnos = new ArrayList<>();
    private final ExcelReader lector = new ExcelReader();

    /**
     * Importa los alumnos desde el Excel. Reemplaza lo importado antes.
     * Devuelve cuantos alumnos se cargaron (0 si el archivo no se pudo leer).
     */
    public int importar(String rutaArchivo) {
        ArrayList<Alumno> leidos = lector.leerAlumnos(rutaArchivo);
        alumnos.clear();
        alumnos.addAll(leidos);
        return alumnos.size();
    }

    public boolean estaVacia() {
        return alumnos.isEmpty();
    }

    public void mostrar() {
        System.out.println("--------------------------------------------------------------------------------");
        for (Alumno a : alumnos) {
            System.out.println(a);
        }
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("Total de alumnos: " + alumnos.size());
    }

    /** Ordena la coleccion con Selection Sort segun datos recibidos */
    public void ordenar(Comparator<Alumno> criterio) {
        Ordenamiento.seleccion(alumnos, criterio);
    }
}
