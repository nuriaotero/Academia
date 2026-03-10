public class Profesor extends Persona {

    private double sueldo;

    public Profesor(String nombre, String dni, int edad, double sueldo) {
        super(nombre, dni, edad);
        this.sueldo = sueldo;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = Math.round(sueldo * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return "Profesor -> " + super.toString() +
                "\nSueldo: " + String.format("%.2f", sueldo);
    }
}