package PEDIDOS;

public class MainProducto {
    public static void main(String[] args) {
        Comida comida1 = new Comida("Arroz con pollo", 13.30, 1, "Rápida");
        Bebida bebida1 = new Bebida("Jugo de piña", 4.00, 3, true);
        Postre postre1 = new Postre("gelatina", 10.00, 2, true);

        System.out.println("=======================");
        comida1.preparar();
        bebida1.servir();
        postre1.mostrarTipo();

        System.out.println("\n========================");
        comida1.mostrarInfo();
        bebida1.mostrarInfo();

        System.out.println("\n=======================");
        System.out.println(comida1);
        System.out.println(bebida1);
        System.out.println(postre1);

        double totalPedido = comida1.calcularTotal() + bebida1.calcularTotal() + postre1.calcularTotal();
        System.out.println("\nTotal a pagar: S/." + totalPedido);
    }
}

