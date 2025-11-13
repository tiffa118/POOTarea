package PEDIDOS;

public class Bebida extends Producto {
    private boolean conHielo;

    public Bebida(String nombre, double precio, int cantidad, boolean conHielo) {
        super(nombre, precio, cantidad);
        this.conHielo = conHielo;
    }

    public void servir() {
        if (conHielo)
            System.out.println("Sirviendo " + getNombre() + " con hielo ");
        else
            System.out.println("Sirviendo " + getNombre() + " sin hielo");
    }

    @Override
    public String toString() {
        return "Bebida{" +
                "nombre='" + getNombre() + '\'' +
                ", conHielo=" + conHielo +
                ", total=" + calcularTotal() +
                '}';
    }
}

