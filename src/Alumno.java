public class Alumno extends Persona {

    private double nota;

    public Alumno(String nombre, String dni, int edad, double nota) {
        super(nombre, dni, edad);
        this.nota = nota;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = Math.round(nota * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return "Alumno -> " + super.toString() +
                "\nNota: " + String.format("%.2f", nota);
    }
}