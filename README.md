# Comparadores de Alumno

Archivo: ComparadoresAlumno.java.
Trae tres Comparator<Alumno> listos, como constantes:

- `ComparadoresAlumno.POR_CARNET` → carnet ascendente
- `ComparadoresAlumno.POR_APELLIDO` → apellido ascendente
- `ComparadoresAlumno.POR_PROMEDIO_DESC` → promedio descendente

## Cómo implementarlo en el Main

Cada opción del menú solo pasa el comparador que le toca al ordenamiento:

```java
case 3:
    gestion.ordenar(ComparadoresAlumno.POR_CARNET);
    gestion.mostrarAlumnos();
    break;
case 4:
    gestion.ordenar(ComparadoresAlumno.POR_APELLIDO);
    gestion.mostrarAlumnos();
    break;
case 5:
    gestion.ordenar(ComparadoresAlumno.POR_PROMEDIO_DESC);
    gestion.mostrarAlumnos();
    break;
```

Y `GestionAlumnos.ordenar` se lo pasa al Selection Sort:

```java
public void ordenar(Comparator<Alumno> comparador) {
    Ordenamiento.seleccion(alumnos, comparador);
}
```

Sin `GestionAlumnos`, directo con la lista:

```java
Ordenamiento.seleccion(alumnos, ComparadoresAlumno.POR_APELLIDO);
```

## Probarlos

Ejecutar `Lab4LectorExcel.java`: ordena 5 alumnos de ejemplo con cada criterio y los imprime.
