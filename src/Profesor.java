public class Profesor extends Persona {

    private double sueldo;

    public Profesor(String nombre, String dni, int edad) {
        super(nombre, dni, edad);
        this.sueldo = 0;
    }

    public void setSueldo(double sueldo) {
        // Redondeamos a 2 decimales al guardar
        this.sueldo = Math.round(sueldo * 100.0) / 100.0;
    }

    public double getSueldo() {
        return sueldo;
    }

    @Override
    public String toString() {
        // Mostramos el sueldo con 2 decimales
        return "Profesor -> " + super.toString() + " | Sueldo: " + String.format("%.2f", sueldo);
    }
}