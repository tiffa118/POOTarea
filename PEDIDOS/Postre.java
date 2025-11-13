package PEDIDOS;

public class Postre extends Producto {
    private boolean esFrio;

    public Postre(String nombre, double precio, int cantidad, boolean esFrio) {
        super(nombre, precio, cantidad);
        this.esFrio = esFrio;
    }

    public void mostrarTipo() {
        if (esFrio)
            System.out.println(getNombre() + " es un postre frío ");
        else
            System.out.println(getNombre() + " es un postre caliente ");
    }

    @Override
    public String toString() {
        return "Postre{" +
                "nombre='" + getNombre() + '\'' +
                ", esFrio=" + esFrio +
                ", total=" + calcularTotal() +
                '}';
    }
}
