import java.util.ArrayList;

class Materia {

    private String nombre;
    private String codigo;
    private int creditos;
    private double calificacion;

    // Constructor
    public Materia(String nombre, String codigo, int creditos, double calificacion) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.creditos = creditos;
        this.calificacion = calificacion;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public int getCreditos() { return creditos; }
    public void setCreditos(int creditos) { this.creditos = creditos; }

    public double getCalificacion() { return calificacion; }
    public void setCalificacion(double calificacion) { this.calificacion = calificacion; }
}

class Estudiante {

    // Atributos privados
    private String nombre;
    private String apellido;
    private int edad;
    private String carrera;
    private double promedio;

    // Nuevo: listado de materias
    private ArrayList<Materia> materias = new ArrayList<>();

    // Constructor sin parámetros
    public Estudiante() {}

    // Constructor con parámetros
    public Estudiante(String nombre, String apellido, int edad, String carrera, double promedio) {
        setNombre(nombre);
        setApellido(apellido);
        setEdad(edad);
        setCarrera(carrera);
        setPromedio(promedio);
    }

    // Getters y setters (con validación)
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            System.out.println("Error: el nombre no puede estar vacío.");
        } else { this.nombre = nombre; }
    }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) {
        if (apellido == null || apellido.trim().isEmpty()) {
            System.out.println("Error: el apellido no puede estar vacío.");
        } else { this.apellido = apellido; }
    }

    public int getEdad() { return edad; }
    public void setEdad(int edad) {
        if (edad <= 16) {
            System.out.println("Error: la edad debe ser mayor a 16 años.");
        } else { this.edad = edad; }
    }

    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }

    public double getPromedio() { return promedio; }
    public void setPromedio(double promedio) {
        if (promedio < 0 || promedio > 10) {
            System.out.println("Error: el promedio debe estar entre 0 y 10.");
        } else { this.promedio = promedio; }
    }

    public void agregarMateria(Materia materia) {
        materias.add(materia);
    }

    public double calcularPromedio() {
        if (materias.isEmpty()) {
            return 0;
        }

        double suma = 0;
        for (Materia m : materias) {
            suma += m.getCalificacion();
        }

        return suma / materias.size();
    }
}

class Carrera {

    private String nombre;
    private ArrayList<Estudiante> estudiantes = new ArrayList<>();

    public Carrera(String nombre) {
        this.nombre = nombre;
    }

    public void agregarEstudiante(Estudiante e) {
        estudiantes.add(e);
    }

    public void listarEstudiantes() {
        System.out.println("\n--- ESTUDIANTES DE LA CARRERA " + nombre.toUpperCase() + " ---");
        for (Estudiante e : estudiantes) {
            System.out.println("- " + e.getNombre() + " " + e.getApellido());
        }
    }

    public Estudiante buscarEstudiante(String nombreBuscado) {
        for (Estudiante e : estudiantes) {
            if (e.getNombre().equalsIgnoreCase(nombreBuscado)) {
                return e;
            }
        }
        return null;
    }
}

class Universidad {

    private String nombre;
    private String direccion;
    private ArrayList<Estudiante> estudiantes = new ArrayList<>();

    public Universidad(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public void agregarEstudiante(Estudiante e) {
        estudiantes.add(e);
    }
}

public class Main {
    public static void main(String[] args) {

        // Crear carrera
        Carrera carrera = new Carrera("Ingeniería en Sistemas");

        // Crear estudiantes
        Estudiante e1 = new Estudiante("Ana", "García", 20, "Ingeniería", 0);
        Estudiante e2 = new Estudiante("Luis", "Martínez", 22, "Ingeniería", 0);
        Estudiante e3 = new Estudiante("María", "Lopez", 19, "Ingeniería", 0);

        // Agregar estudiantes a la carrera
        carrera.agregarEstudiante(e1);
        carrera.agregarEstudiante(e2);
        carrera.agregarEstudiante(e3);

        // Crear materias
        Materia m1 = new Materia("Programación", "PRG101", 6, 9.5);
        Materia m2 = new Materia("Matemáticas", "MAT102", 5, 8.7);
        Materia m3 = new Materia("Bases de Datos", "BD103", 4, 9.2);

        // Asignar materias a estudiantes
        e1.agregarMateria(m1);
        e1.agregarMateria(m2);

        e2.agregarMateria(m2);
        e2.agregarMateria(m3);

        e3.agregarMateria(m1);
        e3.agregarMateria(m3);

        // Mostrar promedios de cada estudiante
        System.out.println("\n--- PROMEDIOS ---");
        System.out.println(e1.getNombre() + ": " + e1.calcularPromedio());
        System.out.println(e2.getNombre() + ": " + e2.calcularPromedio());
        System.out.println(e3.getNombre() + ": " + e3.calcularPromedio());

        // Listar estudiantes de la carrera
        carrera.listarEstudiantes();

        // Mostrar búsqueda de estudiante
        System.out.println("\n--- BUSCAR ESTUDIANTE ---");
        Estudiante encontrado = carrera.buscarEstudiante("Luis");
        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado.getNombre() + " " + encontrado.getApellido());
        } else {
            System.out.println("No encontrado.");
        }
    }
}
