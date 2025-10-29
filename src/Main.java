import entidades.Alumno;
import entidades.Empleado;
import entidades.Libro;
import entidades.Producto;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        System.out.println("\n\n\n==========  Caso 1: Alumnos ===========\n\n\n");

        List<Alumno> alumnos = List.of(
                new Alumno("Ana", 8, "Maatemática"),
                new Alumno("Luiss", 5, "Historiaa"),
                new Alumno("María", 9, "Maatemática"),
                new Alumno("Caarlos", 7, "Historiaa"),
                new Alumno("Elena", 6, "Inglés"),
                new Alumno("Pablo", 10, "Maatemática")
        );

        // aprobados en mayúsculas y ordenados
        List<String> aprobados = alumnos.stream()
                .filter(a -> a.getNota() >= 7)
                .map(a -> a.getNombre().toUpperCase())
                .sorted()
                .toList();

        System.out.println("Aprobados: " + aprobados);

        // promedio general
        double promedio = alumnos.stream()
                .mapToDouble(Alumno::getNota)
                .average()
                .orElse(0);
        System.out.println("Promedio general: " + promedio);

        // agrupar por curso
        Map<String, List<Alumno>> porCurso = alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::getCurso));
        System.out.println("Agrupados por curso:" + porCurso);

        // 3 mejores notas
        List<Alumno> top3 = alumnos.stream()
                .sorted(Comparator.comparingDouble(Alumno::getNota).reversed())
                .limit(3)
                .toList();
        System.out.println("Top 3 " + top3.stream().map(Alumno::getNombre).toList());


        // caso nro 2 de productos
        System.out.println("\n\n\n==========  Caso 2: Productos ===========\n\n\n");

        List<Producto> productos = List.of(
                new Producto("TV", "Electrónica", 500, 10),
                new Producto("Celular", "Electrónica", 300, 20),
                new Producto("Mouse", "Accesorios", 50, 100),
                new Producto("Teclado", "Accesorios", 120, 40),
                new Producto("Silla", "Muebles", 250, 15)
        );

        // precio mayor a 100 ordenados desc
        List<Producto> caros = productos.stream()
                .filter(p -> p.getPrecio() > 100)
                .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
                .toList();
        System.out.println("Productos > $100: " + caros.stream().map(Producto::getNombre).toList());

        // agrupar por categoría y sumar stock
        Map<String, Integer> stockPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.summingInt(Producto::getStock)
                ));
        System.out.println("Stock total por categoría: " + stockPorCategoria);

        // string con nombre y precio separado por ;
        String resumen = productos.stream()
                .map(p -> p.getNombre() + " ($" + p.getPrecio() + ")")
                .collect(Collectors.joining("; "));
        System.out.println("Resumen: " + resumen);

        // promedio general y por categoría
        double promedioGeneral = productos.stream()
                .mapToDouble(Producto::getPrecio)
                .average()
                .orElse(0);
        System.out.println("Promedio general: " + promedioGeneral);

        Map<String, Double> promedioPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.averagingDouble(Producto::getPrecio)
                ));
        System.out.println("Promedio por categoría: " + promedioPorCategoria);

        System.out.println("\n\n\n==========  Caso 3: Libros ===========\n\n\n");
        // caso nro 3 de libro
        List<Libro> libros = List.of(
                new Libro("Java Básico", "Ana Torres", 250, 30),
                new Libro("Spring Boot Avanzado", "Luis Pérez", 400, 45),
                new Libro("Hibernate en Acción", "Luis Pérez", 350, 40),
                new Libro("Algoritmos", "María López", 500, 60)
        );

        // libros con más de 300 paginas y ordenado
        List<String> titulos = libros.stream()
                .filter(l -> l.getPaginas() > 300)
                .map(Libro::getTitulo)
                .sorted()
                .toList();
        System.out.println("Libros con mas de 300 paginas: " + titulos);

        // promedio de paginas
        double promedioPaginas = libros.stream()
                .mapToInt(Libro::getPaginas)
                .average()
                .orElse(0);
        System.out.println("Promedio paginas: " + promedioPaginas);

        // agrupar por autor y contar libros
        Map<String, Long> librosPorAutor = libros.stream()
                .collect(Collectors.groupingBy(
                        Libro::getAutor,
                        Collectors.counting()
                ));
        System.out.println("Libros por autor: " + librosPorAutor);

        // libro mas caro
        libros.stream()
                .max(Comparator.comparingDouble(Libro::getPrecio))
                .ifPresent(l -> System.out.println("libro mas caro: " + l.getTitulo() + " ($" + l.getPrecio() + ")"));

        //caso nro 4 de empleados
        System.out.println("\n\n\n==========  Caso 4: Empleados ===========\n\n\n");
        List<Empleado> empleados = List.of(
                new Empleado("Ana", "IT", 3000, 25),
                new Empleado("Luis", "Ventas", 2500, 30),
                new Empleado("María", "IT", 1800, 28),
                new Empleado("Carlos", "HR", 2200, 35),
                new Empleado("Elena", "Ventas", 3200, 24)
        );

        // salario de mas de  2000 ordenado desc
        List<Empleado> altos = empleados.stream()
                .filter(e -> e.getSalario() > 2000)
                .sorted(Comparator.comparingDouble(Empleado::getSalario).reversed())
                .toList();
        System.out.println("Salario de mas de 2000: " + altos.stream().map(Empleado::getNombre).toList());

        //promedio general
        double promedio2 = empleados.stream()
                .mapToDouble(Empleado::getSalario)
                .average()
                .orElse(0);
        System.out.println("Promedio general salario: " + promedio2);

        // agrupar por departamento y sumar salarios
        Map<String, Double> sumaPorDepto = empleados.stream()
                .collect(Collectors.groupingBy(
                        Empleado::getDepartamento,
                        Collectors.summingDouble(Empleado::getSalario)
                ));
        System.out.println("Suma de salarios por depto: " + sumaPorDepto);

        // los 2 empleados más jovenes
        List<String> jovenes = empleados.stream()
                .sorted(Comparator.comparingInt(Empleado::getEdad))
                .limit(2)
                .map(Empleado::getNombre)
                .toList();
        System.out.println("Más jovenes: " + jovenes);

    }
}