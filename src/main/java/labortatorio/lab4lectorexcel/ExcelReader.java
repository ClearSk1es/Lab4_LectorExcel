/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labortatorio.lab4lectorexcel;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class ExcelReader {

    private final DataFormatter formateador = new DataFormatter();

   
    public ArrayList<Alumno> leerAlumnos(String rutaArchivo) {
        ArrayList<Alumno> alumnos = new ArrayList<>();

        try (FileInputStream archivo = new FileInputStream(rutaArchivo);
             Workbook libro = new XSSFWorkbook(archivo)) {

            Sheet hoja = libro.getSheetAt(0); // primera hoja del libro

            for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                if (fila == null) {
                    continue; 
                }

                try {
                    Alumno alumno = convertirFilaAAlumno(fila);
                    if (alumno != null) {
                        alumnos.add(alumno);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Fila " + (i + 1) + " omitida: dato numérico inválido.");
                }
            }

        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo Excel: " + e.getMessage());
        }

        return alumnos;
    }

    private Alumno convertirFilaAAlumno(Row fila) {
        String carnet   = obtenerTexto(fila.getCell(0));
        String nombre   = obtenerTexto(fila.getCell(1));
        String apellido = obtenerTexto(fila.getCell(2));
        String carrera  = obtenerTexto(fila.getCell(4));

        if (carnet.isEmpty() || nombre.isEmpty() || apellido.isEmpty() || carrera.isEmpty()) {
            System.out.println("Fila " + (fila.getRowNum() + 1) + " omitida: faltan datos.");
            return null;
        }

        int edad        = (int) obtenerNumero(fila.getCell(3));
        double promedio = obtenerNumero(fila.getCell(5));
        int anioIngreso = (int) obtenerNumero(fila.getCell(6));

        return new Alumno(carnet, nombre, apellido, edad, carrera, promedio, anioIngreso);
    }

    private String obtenerTexto(Cell celda) {
        if (celda == null) {
            return "";
        }
        return formateador.formatCellValue(celda).trim();
    }

   
    private double obtenerNumero(Cell celda) {
        if (celda == null) {
            throw new NumberFormatException("Celda vacía");
        }
        if (celda.getCellType() == CellType.NUMERIC) {
            return celda.getNumericCellValue();
        }
        return Double.parseDouble(obtenerTexto(celda).replace(',', '.'));
    }
}