public class Alumno extends Persona {

    private double nota;

    public Alumno(String nombre, String dni, int edad) {
        super(nombre, dni, edad);
        this.nota = 0;
    }

    public void setNota(double nota) {
        // Redondeamos a 2 decimales al guardar
        this.nota = Math.round(nota * 100.0) / 100.0;
    }

    public double getNota() {
        return nota;
    }

    @Override
    public String toString() {
        // Mostramos la nota con 2 decimales
        return "Alumno -> " + super.toString() + " | Nota: " + String.format("%.2f", nota);
    }
}