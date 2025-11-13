package GEOMETRICAS;

public class Cuadrado extends Figura {
    private double lado;

    public Cuadrado(String nombre, double lado) {
        super(nombre);
        this.lado = lado;
    }

    public double calcularArea() {
        return lado * lado;
    }

    public double calcularPerimetro() {
        return 4 * lado;
    }

    @Override
    public String toString() {
        return "Cuadrado{" +
                "nombre='" + getNombre() + '\'' +
                ", lado=" + lado +
                ", área=" + calcularArea() +
                ", perímetro=" + calcularPerimetro() +
                '}';
    }
}
