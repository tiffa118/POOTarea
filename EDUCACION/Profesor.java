package EDUCACION;

public class Profesor extends Persona{
    private String especialidad;
    private double salario;

    public Profesor(String nombre, int edad, String dni, String especialidad, double salario){
        super(nombre, edad, dni);
        this.especialidad = especialidad;
        this.salario = salario;
    }
    public void dictarClases(){
        System.out.println(getNombre() + "esta dictando una clase de " + especialidad + " . ");
    }

    @Override
    public String toString() {
        return "Profesor{" +
                "especialidad='" + especialidad + '\'' +
                ", salario=" + salario +
                '}';
    }
}
