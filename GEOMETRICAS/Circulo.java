package GEOMETRICAS;

public class Circulo extends Figura {
    private double radio;

    public Circulo(String nombre, double radio) {
        super(nombre);
        this.radio = radio;
    }

    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }

    @Override
    public String toString() {
        return "Círculo{" +
                "nombre='" + getNombre() + '\'' +
                ", radio=" + radio +
                ", área=" + calcularArea() +
                ", perímetro=" + calcularPerimetro() +
                '}';
    }
}
