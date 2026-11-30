## Lab4LectorExcel – Gestión de Alumnos (Java + Maven + Excel)

Aplicación de consola desarrollada en Java con Apache Maven. Lee un archivo de Microsoft Excel (`Alumnos.xlsx`) con Apache POI, convierte cada fila en un objeto `Alumno`, los almacena en un `ArrayList` y los ordena por distintos criterios mediante `Comparator`, usando un algoritmo de ordenamiento por selección (Selection Sort) implementado manualmente.

## Requisitos

- JDK 17 o superior (debe coincidir con `maven.compiler.release` del `pom.xml`).
- Apache NetBeans (incluye Maven) o Apache Maven 3.8+ instalado.
- Conexión a internet la primera vez, para que Maven descargue Apache POI.

## Cómo configurar y ejecutar

### Opción A: Apache NetBeans (recomendada)

1. Clonar el repositorio: `git clone https://github.com/[USUARIO]/[REPOSITORIO].git`
2. En NetBeans: File > Open Project y seleccionar la carpeta clonada.
3. Clic derecho sobre el proyecto > Clean and Build (descarga las dependencias).
4. Clic derecho sobre el proyecto > Run (o F6).

### Opción B: Terminal

Desde la carpeta raíz del proyecto (la que contiene `pom.xml` y `Alumnos.xlsx`):

```
mvn compile exec:java -Dexec.mainClass=labortatorio.lab4lectorexcel.Lab4LectorExcel
```

**Importante:** el archivo `Alumnos.xlsx` debe estar en la carpeta raíz del proyecto. Si está en otra ubicación, en la opción 1 del menú se puede escribir la ruta completa del archivo.

## Uso

Al iniciar se muestra el siguiente menú:

![[Screenshot 2026-11-29 221151.png]]


```
1. Importar estudiantes desde Excel
2. Mostrar estudiantes importados
3. Ordenar por carnet (ascendente)
4. Ordenar por apellido (ascendente)
5. Ordenar por promedio (descendente)
6. Salir
```

Pasos sugeridos para probar la aplicación:

1. Opción 1 y presionar Enter (usa `Alumnos.xlsx`). Debe indicar que se importaron 20 alumnos.
2. Opción 2 para ver todos los registros con sus propiedades.
3. Opción 5, luego 4 y luego 3 para ver cada ordenamiento.

Las opciones 2 a 5 requieren haber importado los datos antes (opción 1). Cada ordenamiento modifica la lista en memoria y muestra el resultado de inmediato.

Resultados esperados con el archivo proporcionado:

|Opción|Primer registro|Último registro|
|---|---|---|
|5 – Promedio descendente|2023012 Valeria Cruz (9.8)|2023005 Pedro Ramirez (7.5)|
|4 – Apellido ascendente|2023015 Oscar Aguilar|2023013 Ricardo Vasquez|
|3 – Carnet ascendente|2023001 Carlos Martinez|2023020 Patricia Alvarado|

## Formato del archivo Excel

La primera fila contiene los encabezados y no se interpreta como registro. Cada fila siguiente es un estudiante, con las columnas en este orden:

|Carnet|Nombre|Apellido|Edad|Carrera|Promedio|AnioIngreso|
|---|---|---|---|---|---|---|
|2023001|Carlos|Martinez|21|Ingenieria en Sistemas|8.75|2023|

Las filas vacías o con datos numéricos inválidos se omiten y se muestra un aviso con el número de fila.

## Estructura del proyecto

```
Lab4LectorExcel/
├── Alumnos.xlsx
├── pom.xml
└── src/main/java/labortatorio/lab4lectorexcel/
    ├── Alumno.java
    ├── ExcelReader.java
    ├── ComparadoresAlumno.java
    ├── Ordenamiento.java
    ├── GestionAlumnos.java
    └── Lab4LectorExcel.java
```

|Clase|Responsabilidad|
|---|---|
|`Alumno`|Representa a un estudiante: carnet, nombre, apellido, edad, carrera, promedio y año de ingreso.|
|`ExcelReader`|Lee el archivo `.xlsx` con Apache POI y convierte cada fila válida en un `Alumno`.|
|`ComparadoresAlumno`|Criterios de comparación con `Comparator`: carnet, apellido y promedio.|
|`Ordenamiento`|Implementación manual de Selection Sort, que recibe la lista y un `Comparator`.|
|`GestionAlumnos`|Administra el `ArrayList<Alumno>`: importar, mostrar y ordenar.|
|`Lab4LectorExcel`|Clase principal: menú de opciones y coordinación de la aplicación.|

## Trabajo colaborativo

- Repositorio público en GitHub con ramas por integrante y pull requests hacia `develop` / `main`.
- Las tareas se organizan en GitHub Projects con las columnas Pendiente, En progreso, En revisión y Finalizado, cada una con responsable y horas estimadas.
- Tablero del proyecto: [https://github.com/users/ClearSk1es/projects/2]

![[Screenshot 2026-11-26 201004 1.png]]

![[Screenshot 2026-11-29 161009.png]]

![[Screenshot 2026-11-29 161042.png]]
## Equipo

| Integrante            | Responsabilidad                                                        |
| --------------------- | ---------------------------------------------------------------------- |
| Marck (líder)         | Repositorio, GitHub Projects, `GestionAlumnos`, clase principal y menú |
| Marcelo | Clase `Alumno`                                                         |
| Jose | `ExcelReader` con Apache POI                                           |
| Stewar | Comparadores (`ComparadoresAlumno`)                                    |
| Ander | Algoritmo Selection Sort (`Ordenamiento`)                              |

## Tecnologías

Java, Apache Maven, Apache POI 5.2.5 (`poi-ooxml`), Git y GitHub.