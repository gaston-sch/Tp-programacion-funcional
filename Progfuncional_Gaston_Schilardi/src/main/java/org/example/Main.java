package org.example;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.Map; // Necesitarás importar Map
import java.util.Comparator; // Necesitarás importar Comparator

public class Main {

    public static void main (String[] args) {

        List<Alumno> alumnos = List.of(
                new Alumno("sofia", "Algoritmos", 9),
                new Alumno("martin", "Física", 6),
                new Alumno("lucia", "Bases de Datos", 8),
                new Alumno("tomas", "Paradigmas", 5),
                new Alumno("camila", "Sintaxis", 7),
                new Alumno("diego", "Matemática", 4),
                new Alumno("valentina", "Programación", 10),
                new Alumno("agustin", "Estadística", 2)
        );


        /* 1.Dada la clase Alumno(nombre, nota, curso):
            1. Obtener los nombres de los alumnos aprobados (nota ≥ 7) en mayúsculas y
ordenados.
            2. Calcular el promedio general de notas.
            3. Agrupar alumnos por curso usando Collectors.groupingBy().
            4. Obtener los 3 mejores promedios.   */


        System.out.println();
        System.out.println("Caso practico numero 1");

        List<String> nombresAprobados = alumnos.stream()
                //dejamos los que hayan aprobado
                .filter(a -> a.getNota() >= 7)
                //pasamos a mayusculas
                .map(a -> a.getNombre().toUpperCase())
                //ordenamos
                .sorted()
                //operacion final
                .collect(Collectors.toList());

        System.out.println("Alumnos Aprobados: " + nombresAprobados);

        System.out.println();

        Double promedioGeneral = alumnos.stream()
                //operacion final
                .collect(Collectors.averagingDouble(Alumno::getNota));

        System.out.println("Promedio General: " + promedioGeneral);

        System.out.println();

        Map<String, List<Alumno>> alumnosPorCurso = alumnos.stream()
                //operacion final
                .collect(Collectors.groupingBy(Alumno::getCurso));

        System.out.println("Alumnos por Curso: " + alumnosPorCurso);

        System.out.println();

        List<Alumno> top3Alumnos = alumnos.stream()
                .sorted(Comparator.comparingDouble(Alumno::getNota).reversed()) // Ordena de mayor a menor nota
                .limit(3) // Toma solo los 3 primeros
                //operacion final
                .collect(Collectors.toList());

        System.out.println("Top 3 Alumnos: " + top3Alumnos);

          /* 2. Caso Práctico
Dada la clase Producto(nombre, categoria, precio, stock):
            1. Listar los productos con precio mayor a 100, ordenados por precio
descendente.
            2. Agrupar productos por categoría y calcular el stock total.
            3. Generar un String separando con “;” cada producto que contenga nombre y
precio, usando map + collect(joining).
            4. Calcular el precio promedio general y por categoría.  */

        System.out.println();
        System.out.println("Caso practico numero 2");

        List<Producto> productos = List.of(
                new Producto("café molido","alimento", 135,12),
                new Producto("aceite de oliva","alimento", 275,6),
                new Producto("detergente","limpieza", 180,9),
                new Producto("shampoo","higiene", 95,14),
                new Producto("papel higiénico","higiene", 210,20)
        );
        System.out.println();

        List<Producto> productosCarosOrdenados = productos.stream()
                .filter(p -> p.getPrecio() > 100)
                .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
                .collect(Collectors.toList());

        System.out.println(" Productos (Precio > 100) Ordenados: " + productosCarosOrdenados);
        System.out.println();

        Map<String, Integer> stockTotalPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.summingInt(Producto::getStock)
                ));

        System.out.println(" Stock Total por Categoría: " + stockTotalPorCategoria);

        System.out.println();
        String productosFormateados = productos.stream()
                .map(p -> p.getNombre() + " (Precio: " + p.getPrecio() + ")") // Formato "Nombre (Precio: 120)"
                .collect(Collectors.joining("; ")); // Une todo con "; "

        System.out.println(" Listado de Productos: " + productosFormateados);

        System.out.println();

        Double promedioGeneralp = productos.stream()
                .collect(Collectors.averagingDouble(Producto::getPrecio));

        System.out.println(" Promedio General de Precios: " + promedioGeneralp);
        System.out.println();

        Map<String, Double> promedioPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.averagingDouble(Producto::getPrecio)
                ));

        System.out.println(" Promedio por Categoría: " + promedioPorCategoria);
        System.out.println();


         /* 3.Dada la clase Libro(titulo, autor, paginas, precio):
            1. Listar los títulos de los libros con más de 300 páginas, ordenados
alfabéticamente.
            2. Calcular el promedio de páginas de todos los libros.
            3. Agrupar los libros por autor y contar cuántos libros tiene cada uno.
            4. Obtener el libro más caro de la lista.  */

        System.out.println();
        System.out.println("Caso practico numero 3");

        List<Libro> libros = List.of(
                new Libro("Arquitectura de Software","Ana Pérez",420,820),
                new Libro("Patrones de Diseño","Luis Romero",350,650),
                new Libro("Introducción a la IA","Marina Soto",280,710),
                new Libro("Microservicios en Producción","Carlos Díaz",310,540),
                new Libro("Ciencia de Datos Práctica","Elena Ruiz",290,480),
                new Libro("Redes Modernas","Nicolás Vera",360,590)
        );
        System.out.println();
        List<String> titulosLargosOrdenados = libros.stream()
                .filter(l -> l.getPaginas() > 300)
                .map(Libro::getTitulo)
                .sorted()
                .collect(Collectors.toList());

        System.out.println(" Títulos de Libros (+300 pág): " + titulosLargosOrdenados);


        System.out.println();
        Double promedioPaginas = libros.stream()
                .collect(Collectors.averagingInt(Libro::getPaginas)); // Usamos averagingInt ya que 'paginas' es int

        System.out.println(" Promedio de Páginas: " + promedioPaginas);

        System.out.println();
        Map<String, Long> librosPorAutor = libros.stream()
                .collect(Collectors.groupingBy(
                        Libro::getAutor,
                        Collectors.counting() // Cuenta cuántos elementos hay en cada grupo (devuelve Long)
                ));

        System.out.println(" Conteo de Libros por Autor: " + librosPorAutor);

        System.out.println();

        Optional<Libro> libroMasCaro = libros.stream()
                .max(Comparator.comparingDouble(Libro::getPrecio));

        System.out.println(" Libro más Caro: " + libroMasCaro.orElse(null)); // Muestra el libro o 'null' si la lista está vacía



         /* 4.Dada la clase Empleado(nombre, departamento, salario, edad):
            1. Obtener la lista de empleados cuyo salario sea mayor a 2000, ordenados
por salario descendente.
            2. Calcular el salario promedio general.
            3. Agrupar los empleados por departamento y calcular la suma de salarios de
cada uno.
            4. Obtener los nombres de los 2 empleados más jóvenes. */

        System.out.println();
        System.out.println("Caso practico numero 4");

        List<Empleado> empleados = List.of(
                new Empleado ("franco","IT",27,2300),
                new Empleado ("marta","Ventas",41,2600),
                new Empleado ("erika","RRHH",24,2150),
                new Empleado ("nicolás","Soporte",33,1950),
                new Empleado ("belén","Marketing",22,2100)
        );

        System.out.println();
        List<Empleado> empleadosSalarioAlto = empleados.stream()
                .filter(e -> e.getSalario() > 2000)
                .sorted(Comparator.comparingDouble(Empleado::getSalario).reversed())
                .collect(Collectors.toList());

        System.out.println(" Empleados (Salario > 2000) Ordenados: " + empleadosSalarioAlto);

        System.out.println();
        Double salarioPromedioGeneral = empleados.stream()
                .collect(Collectors.averagingDouble(Empleado::getSalario));

        System.out.println(" Salario Promedio General: " + salarioPromedioGeneral);


        System.out.println();
        Map<String, Double> sumaSalariosPorDepto = empleados.stream()
                .collect(Collectors.groupingBy(
                        Empleado::getDepartamento,
                        Collectors.summingDouble(Empleado::getSalario)
                ));

        System.out.println(" Suma de Salarios por Departamento: " + sumaSalariosPorDepto);


        System.out.println();
        List<String> nombresMasJovenes = empleados.stream()
                .sorted(Comparator.comparingInt(Empleado::getEdad)) // Ordena por edad, de menor a mayor
                .limit(2) // Se queda con los 2 primeros
                .map(Empleado::getNombre) // Extrae solo el nombre
                .collect(Collectors.toList());

        System.out.println(" Nombres de los 2 Empleados más Jóvenes: " + nombresMasJovenes);


    }}
