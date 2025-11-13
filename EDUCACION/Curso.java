package EDUCACION;

public class Curso {
    private String nombreCurso;
    private int duracion;
    private Profesor profesor;

    public Curso(String nombreCurso, int duracion, Profesor profesor) {
        this.nombreCurso = nombreCurso;
        this.duracion = duracion;
        this.profesor = profesor;
    }

    public void mostrarCurso(){
        System.out.println("curso: " + nombreCurso +  "(" + duracion + "horas)");
        System.out.println("Profesor a cargo es: " + profesor.getNombre());
    }

    @Override
    public String toString() {
        return "Curso{" +
                "nombreCurso='" + nombreCurso + '\'' +
                ", duracion=" + duracion +
                ", profesor=" + profesor +
                '}';
    }
}
