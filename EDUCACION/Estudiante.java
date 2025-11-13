package EDUCACION;

public class Estudiante extends Persona {
    private String codigo;
    private double promedio;

    public Estudiante(String nombre, int edad, String dni, String codigo, double promedio) {
        super(nombre,edad,dni);
        this.codigo = codigo;
        this.promedio = promedio;
    }
     public void estudiar(){
         System.out.println(getNombre() + " esta estudiando para mejorar su promedio ");
     }
     public void mostrarPromedio(){
         System.out.println("el promedio de " + getNombre() + " es: " + promedio);
     }

    @Override
    public String toString() {
        return "Estudiante{" +
                "codigo='" + codigo + '\'' +
                ", promedio=" + promedio +
                '}';
    }
}
