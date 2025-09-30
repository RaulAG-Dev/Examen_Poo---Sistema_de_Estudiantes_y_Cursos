public class Curso{
    private String nombreCurso;
    private int creditos;

     public Curso(String nombre) { // <--- ¡Añadir este constructor!
        this.nombre = nombre;
    }


    //Setters y getters

    public String getNombreCurso(){
        return nombreCurso;
    }

    public int getCreditos(){
        return creditos;
    }

    public void setNombreCurso(String nombreCurso){
        this.nombreCurso = nombreCurso;
    }

    public void setCreditos(int creditos){
        this.creditos = creditos;

    }

    
}