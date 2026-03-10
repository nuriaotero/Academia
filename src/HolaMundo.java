import java.sql.*;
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
            System.out.println("3. Editar alumno");
            System.out.println("4. Borrar alumno");
            System.out.println("5. Volver");

            opcion = leer.nextInt();

            switch (opcion) {

                case 1:
                    crearAlumno();
                    break;

                case 2:
                    asignarNota();
                    break;

                case 3:
                    editarAlumno();
                    break;

                case 4:
                    borrarAlumno();
                    break;

            }

        } while (opcion != 5);
    }
    // ---------- MENU PROFESORES ----------

    public static void menuProfesores() {

        int opcion;

        do {
            System.out.println("\n--- MENU PROFESORES ---");
            System.out.println("1. Crear profesor");
            System.out.println("2. Asignar sueldo");
            System.out.println("3. Editar profesor");
            System.out.println("4. Borrar profesor");
            System.out.println("5. Volver");

            opcion = leer.nextInt();

            switch (opcion) {

                case 1:
                    crearProfesor();
                    break;

                case 2:
                    asignarSueldo();
                    break;

                case 3:
                    editarProfesor();
                    break;

                case 4:
                    borrarProfesor();
                    break;
            }

        } while (opcion != 5);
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

        try {

            System.out.println("Nombre:");
            String nombre = leer.next();

            System.out.println("DNI:");
            String dni = leer.next();

            System.out.println("Edad:");
            int edad = leer.nextInt();

            Connection con = ConexionBD.conectar();

            String sql = "INSERT INTO alumnos(nombre,dni,edad,nota) VALUES(?,?,?,0)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nombre);
            ps.setString(2, dni);
            ps.setInt(3, edad);

            ps.executeUpdate();

            System.out.println("Alumno guardado en la base de datos");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void editarAlumno() {

        try {

            System.out.println("DNI del alumno a editar:");
            String dni = leer.next();
            System.out.println("Editando registro con DNI: " + dni);
            int opcion;

            do {

                System.out.println("\n--- EDITAR ALUMNO ---");
                System.out.println("1. Cambiar nombre");
                System.out.println("2. Cambiar edad");
                System.out.println("3. Cambiar nota");
                System.out.println("4. Volver");

                opcion = leer.nextInt();

                Connection con = ConexionBD.conectar();

                switch (opcion) {

                    case 1:

                        System.out.println("Nuevo nombre:");
                        String nombre = leer.next();

                        String sql1 = "UPDATE alumnos SET nombre=? WHERE dni=?";

                        PreparedStatement ps1 = con.prepareStatement(sql1);

                        ps1.setString(1, nombre);
                        ps1.setString(2, dni);

                        ps1.executeUpdate();

                        System.out.println("Nombre actualizado");
                        break;

                    case 2:

                        System.out.println("Nueva edad:");
                        int edad = leer.nextInt();

                        String sql2 = "UPDATE alumnos SET edad=? WHERE dni=?";

                        PreparedStatement ps2 = con.prepareStatement(sql2);

                        ps2.setInt(1, edad);
                        ps2.setString(2, dni);

                        ps2.executeUpdate();

                        System.out.println("Edad actualizada");
                        break;

                    case 3:

                        leer.nextLine();

                        System.out.println("Nueva nota (coma o punto):");
                        String entrada = leer.nextLine();
                        entrada = entrada.replace(',', '.');

                        double nota = Double.parseDouble(entrada);

                        String sql3 = "UPDATE alumnos SET nota=? WHERE dni=?";

                        PreparedStatement ps3 = con.prepareStatement(sql3);

                        ps3.setDouble(1, nota);
                        ps3.setString(2, dni);

                        ps3.executeUpdate();

                        System.out.println("Nota actualizada");
                        break;

                }

                con.close();

            } while (opcion != 4);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void borrarAlumno() {

        try {

            System.out.println("DNI del alumno a borrar:");
            String dni = leer.next();

            Connection con = ConexionBD.conectar();

            String sql = "DELETE FROM alumnos WHERE dni=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, dni);

            int filas = ps.executeUpdate();

            if (filas > 0)
                System.out.println("Alumno eliminado");
            else
                System.out.println("Alumno no encontrado");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void editarProfesor() {

        try {

            System.out.println("DNI del profesor a editar:");
            String dni = leer.next();
            System.out.println("Editando registro con DNI: " + dni);
            int opcion;

            do {

                System.out.println("\n--- EDITAR PROFESOR ---");
                System.out.println("1. Cambiar nombre");
                System.out.println("2. Cambiar edad");
                System.out.println("3. Cambiar sueldo");
                System.out.println("4. Volver");

                opcion = leer.nextInt();

                Connection con = ConexionBD.conectar();

                switch (opcion) {

                    case 1:

                        System.out.println("Nuevo nombre:");
                        String nombre = leer.next();

                        String sql1 = "UPDATE profesores SET nombre=? WHERE dni=?";

                        PreparedStatement ps1 = con.prepareStatement(sql1);

                        ps1.setString(1, nombre);
                        ps1.setString(2, dni);

                        ps1.executeUpdate();

                        System.out.println("Nombre actualizado");
                        break;

                    case 2:

                        System.out.println("Nueva edad:");
                        int edad = leer.nextInt();

                        String sql2 = "UPDATE profesores SET edad=? WHERE dni=?";

                        PreparedStatement ps2 = con.prepareStatement(sql2);

                        ps2.setInt(1, edad);
                        ps2.setString(2, dni);

                        ps2.executeUpdate();

                        System.out.println("Edad actualizada");
                        break;

                    case 3:

                        leer.nextLine();

                        System.out.println("Nuevo sueldo (coma o punto):");

                        String entrada = leer.nextLine();
                        entrada = entrada.replace(',', '.');

                        double sueldo = Double.parseDouble(entrada);

                        String sql3 = "UPDATE profesores SET sueldo=? WHERE dni=?";

                        PreparedStatement ps3 = con.prepareStatement(sql3);

                        ps3.setDouble(1, sueldo);
                        ps3.setString(2, dni);

                        ps3.executeUpdate();

                        System.out.println("Sueldo actualizado");
                        break;

                }

                con.close();

            } while (opcion != 4);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void borrarProfesor() {

        try {

            System.out.println("DNI del profesor a borrar:");
            String dni = leer.next();

            Connection con = ConexionBD.conectar();

            String sql = "DELETE FROM profesores WHERE dni=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, dni);

            int filas = ps.executeUpdate();

            if (filas > 0)
                System.out.println("Profesor eliminado");
            else
                System.out.println("Profesor no encontrado");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void asignarNota() {

        leer.nextLine();

        try {

            System.out.println("DNI del alumno:");
            String dni = leer.nextLine();
            System.out.println("Editando registro con DNI: " + dni);


            System.out.println("Nota (usa coma o punto):");
            String entrada = leer.nextLine();
            entrada = entrada.replace(',', '.');

            double nota = Double.parseDouble(entrada);

            Connection con = ConexionBD.conectar();

            String sql = "UPDATE alumnos SET nota=? WHERE dni=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, nota);
            ps.setString(2, dni);

            ps.executeUpdate();

            System.out.println("Nota actualizada");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void crearProfesor() {

        try {

            System.out.println("Nombre:");
            String nombre = leer.next();

            System.out.println("DNI:");
            String dni = leer.next();

            System.out.println("Edad:");
            int edad = leer.nextInt();

            Connection con = ConexionBD.conectar();

            String sql = "INSERT INTO profesores(nombre,dni,edad,sueldo) VALUES(?,?,?,0)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nombre);
            ps.setString(2, dni);
            ps.setInt(3, edad);

            ps.executeUpdate();

            System.out.println("Profesor guardado en la base de datos");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void asignarSueldo() {

        leer.nextLine();

        try {

            System.out.println("DNI del profesor:");
            String dni = leer.nextLine();

            System.out.println("Sueldo (usa coma o punto):");

            String entrada = leer.nextLine();
            entrada = entrada.replace(',', '.');

            double sueldo = Double.parseDouble(entrada);

            Connection con = ConexionBD.conectar();

            String sql = "UPDATE profesores SET sueldo=? WHERE dni=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, sueldo);
            ps.setString(2, dni);

            ps.executeUpdate();

            System.out.println("Sueldo actualizado");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void buscarDni() {

        try {

            System.out.println("DNI:");
            String dni = leer.next();

            Connection con = ConexionBD.conectar();

            String sql1 = "SELECT * FROM alumnos WHERE dni=?";
            PreparedStatement ps1 = con.prepareStatement(sql1);
            ps1.setString(1, dni);

            ResultSet rs1 = ps1.executeQuery();

            while (rs1.next()) {

                System.out.println("Alumno -> " +
                        rs1.getString("nombre") + " | " +
                        rs1.getString("dni") + " | " +
                        rs1.getInt("edad") + " | " +
                        rs1.getDouble("nota"));
            }

            String sql2 = "SELECT * FROM profesores WHERE dni=?";
            PreparedStatement ps2 = con.prepareStatement(sql2);
            ps2.setString(1, dni);

            ResultSet rs2 = ps2.executeQuery();

            while (rs2.next()) {

                System.out.println("Profesor -> " +
                        rs2.getString("nombre") + " | " +
                        rs2.getString("dni") + " | " +
                        rs2.getInt("edad") + " | " +
                        rs2.getDouble("sueldo"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void mostrarTodos() {

        try {

            Connection con = ConexionBD.conectar();

            System.out.println("\n--- ALUMNOS ---");

            Statement st1 = con.createStatement();
            ResultSet rs1 = st1.executeQuery("SELECT * FROM alumnos");

            while (rs1.next()) {

                System.out.println(
                        rs1.getString("nombre") + " | " +
                                rs1.getString("dni") + " | " +
                                rs1.getInt("edad") + " | " +
                                rs1.getDouble("nota")
                );
            }

            System.out.println("\n--- PROFESORES ---");

            Statement st2 = con.createStatement();
            ResultSet rs2 = st2.executeQuery("SELECT * FROM profesores");

            while (rs2.next()) {

                System.out.println(
                        rs2.getString("nombre") + " | " +
                                rs2.getString("dni") + " | " +
                                rs2.getInt("edad") + " | " +
                                rs2.getDouble("sueldo")
                );
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}