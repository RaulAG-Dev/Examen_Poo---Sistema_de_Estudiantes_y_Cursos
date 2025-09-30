import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Curso cursoCalculo = new Curso("Cálculo");
        Curso cursoProgramacion = new Curso("Programación");
        Curso cursoAlgebra = new Curso("Álgebra Lineal");


        List<Estudiante> estudianteFMAT = new ArrayList<>();

    
        estudianteFMAT.add(new Estudiante("Ana", cursoProgramacion));
        estudianteFMAT.add(new Estudiante("Eduardo", cursoCalculo));
        
        estudianteFMAT.add(new Estudiante("María"));
        estudianteFMAT.add(new Estudiante("Carlos"));
        

        System.out.println("Información de los Estudiantes");
        for (Estudiante estudiante : estudianteFMAT) {
            System.out.println(estudiante.getInfoEstudiante());
        }
    }
}