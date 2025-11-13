package PEDIDOS;

public class Comida extends Producto {
    private String tipo; // rápida, casera, saludable

    public Comida(String nombre, double precio, int cantidad, String tipo) {
        super(nombre, precio, cantidad);
        this.tipo = tipo;
    }

    public void preparar() {
        System.out.println("Preparando " + getNombre() + " (" + tipo + ")");
    }

    @Override
    public String toString() {
        return "Comida{" +
                "nombre='" + getNombre() + '\'' +
                ", tipo='" + tipo + '\'' +
                ", total=" + calcularTotal() +
                '}';
    }
}

