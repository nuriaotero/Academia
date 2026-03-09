import java.util.Scanner;

public class HolaMundo {
    static Alumno[] alumnos = new Alumno[10];
    static Profesor[] profesores = new Profesor[10];

    static int numAlumnos = 0;
    static int numProfesores = 0;

    static Scanner leer = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;

        do {

            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Alumnos");
            System.out.println("2. Profesores");
            System.out.println("3. Datos");
            System.out.println("4. Salir");
            opcion = leer.nextInt();

            switch (opcion) {

                case 1:
                    menuAlumnos();
                    break;

                case 2:
                    menuProfesores();
                    break;

                case 3:
                    menuDatos();
                    break;

            }

        } while (opcion != 4);

        System.out.println("Programa finalizado.");
    }

    // ---------- MENU ALUMNOS ----------

    public static void menuAlumnos() {

        int opcion;

        do {
            System.out.println("\n--- MENU ALUMNOS ---");
            System.out.println("1. Crear alumno");
            System.out.println("2. Asignar nota");
            System.out.println("3. Volver");

            opcion = leer.nextInt();

            switch (opcion) {

                case 1:
                    crearAlumno();
                    break;

                case 2:
                    asignarNota();
                    break;
            }

        } while (opcion != 3);
    }

    // ---------- MENU PROFESORES ----------

    public static void menuProfesores() {

        int opcion;

        do {
            System.out.println("\n--- MENU PROFESORES ---");
            System.out.println("1. Crear profesor");
            System.out.println("2. Asignar sueldo");
            System.out.println("3. Volver");

            opcion = leer.nextInt();

            switch (opcion) {

                case 1:
                    crearProfesor();
                    break;

                case 2:
                    asignarSueldo();
                    break;
            }

        } while (opcion != 3);
    }

    // ---------- MENU DATOS ----------

    public static void menuDatos() {

        int opcion;

        do {
            System.out.println("\n--- MENU DATOS ---");
            System.out.println("1. Buscar por DNI");
            System.out.println("2. Mostrar todos");
            System.out.println("3. Volver");

            opcion = leer.nextInt();

            switch (opcion) {

                case 1:
                    buscarDni();
                    break;

                case 2:
                    mostrarTodos();
                    break;
            }

        } while (opcion != 3);
    }

    // ---------- FUNCIONES ----------

    public static void crearAlumno() {

        System.out.println("Nombre:");
        String nombre = leer.next();

        System.out.println("DNI:");
        String dni = leer.next();

        System.out.println("Edad:");
        int edad = leer.nextInt();

        alumnos[numAlumnos] = new Alumno(nombre, dni, edad);
        numAlumnos++;
    }

    public static void asignarNota() {

        leer.nextLine();  // limpiar buffer

        System.out.println("DNI del alumno:");
        String dni = leer.nextLine();

        for (int i = 0; i < numAlumnos; i++) {

            if (alumnos[i].getDni().equals(dni)) {

                System.out.println("Nota (usa coma o punto):");
                String entrada = leer.nextLine();
                entrada = entrada.replace(',', '.');
                double nota = Double.parseDouble(entrada);

                alumnos[i].setNota(Math.round(nota * 100.0) / 100.0);
            }
        }
    }

    public static void crearProfesor() {

        System.out.println("Nombre:");
        String nombre = leer.next();

        System.out.println("DNI:");
        String dni = leer.next();

        System.out.println("Edad:");
        int edad = leer.nextInt();

        profesores[numProfesores] = new Profesor(nombre, dni, edad);
        numProfesores++;
    }

    public static void asignarSueldo() {

        leer.nextLine();  // limpia el buffer pendiente

        System.out.println("DNI del profesor:");
        String dni = leer.nextLine();

        for (int i = 0; i < numProfesores; i++) {

            if (profesores[i].getDni().equals(dni)) {

                System.out.println("Sueldo (usa coma o punto):");
                String entrada = leer.nextLine();        // leer línea completa
                entrada = entrada.replace(',', '.');    // reemplaza coma por punto
                double sueldo = Double.parseDouble(entrada);

                // redondear a 2 decimales
                profesores[i].setSueldo(Math.round(sueldo * 100.0) / 100.0);
            }
        }
    }

    public static void buscarDni() {

        System.out.println("DNI:");
        String dni = leer.next();

        for (int i = 0; i < numAlumnos; i++) {

            if (alumnos[i].getDni().equals(dni)) {
                System.out.println(alumnos[i]);
            }
        }

        for (int i = 0; i < numProfesores; i++) {

            if (profesores[i].getDni().equals(dni)) {
                System.out.println(profesores[i]);
            }
        }
    }

    public static void mostrarTodos() {

        System.out.println("\n--- ALUMNOS ---");

        for (int i = 0; i < numAlumnos; i++) {
            System.out.println(alumnos[i]);
        }

        System.out.println("\n--- PROFESORES ---");

        for (int i = 0; i < numProfesores; i++) {
            System.out.println(profesores[i]);
        }
    }
}
