public class Persona {

    protected String nombre;
    protected String dni;
    protected int edad;

    public Persona(String nombre, String dni, int edad) {
        this.nombre = nombre;
        this.dni = dni;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public int getEdad() {
        return edad;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre +
                "\nDNI: " + dni +
                "\nEdad: " + edad;
    }
}