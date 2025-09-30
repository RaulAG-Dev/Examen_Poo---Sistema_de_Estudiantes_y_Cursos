import Curso.java;

public class Estudiante{
    private String nombre;
    private Curso curso;



    //Constructores

    public Estudiante(String nombre, Curso curso){
        this.nombre = nombre;
        this.curso = curso;
    }

    public Estudiante(String nombre){
        this.nombre = nombre;
    }



    public String getInfoEstudiante() {
            String infoCurso;

            if (this.curso != null) {
                infoCurso = this.curso.toString();
            } else {
                infoCurso = "no asignado";
            }

            return "Estudiante: " + this.nombre + ", Curso: " + infoCurso;
        }


//setter y getter

    public String getNombre(){
        return nombre;
    }

    public String getCurso(){
        return curso;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setCurso(Curso curso){
        this.curso = curso;
    }

    
}