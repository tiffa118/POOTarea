package EDUCACION;

public class MainPersona {
    public static void main(String[] args) {
        Profesor Profesor1 = new Profesor("Jose",29,"77533358","computacion",3500.0);
        Estudiante estudiante1 = new Estudiante("Stefany",19,"65487954","N°29",16.5);
        Curso curso1 = new Curso("Seguridad",35,Profesor1);

        System.out.println("==========================");
        Profesor1.presentarse();
        estudiante1.estudiar();
        Profesor1.dictarClases();
        curso1.mostrarCurso();

        System.out.println("=========================");
        System.out.println(Profesor1);
        System.out.println(curso1);


    }
}
