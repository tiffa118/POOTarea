package GEOMETRICAS;

public class MainFigura {
    public static void main(String[] args) {

    Cuadrado cuadr1 = new Cuadrado("Cuadrado", 4);
    Circulo circu1 = new Circulo("Círculo", 3.5);
    Triangulo triang1 = new Triangulo("Triángulo", 5, 4, 2, 3, 6);

        System.out.println("==================================");
        cuadr1.mostrarNombre();
        circu1.mostrarNombre();
        triang1.mostrarNombre();

        System.out.println("\n================================");
        System.out.println(cuadr1);
        System.out.println(circu1);
        System.out.println(triang1);
    }
}

