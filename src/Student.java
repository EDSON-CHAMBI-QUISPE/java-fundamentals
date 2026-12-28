public class Student {

    private final String studentCode;
    private String name;
    private byte clalificacion;
    public final static byte MINIMUM_GRADE = 51;

    public Student(String studentCode, String name, byte calificacion){
        this.name = name;
        this.studentCode = studentCode;
        if(calificacion<0 || calificacion>100){
            throw new IllegalArgumentException("valor incorrecto");
        }
        this.clalificacion = calificacion;
    }

    public void modificarCalificacion(byte calificacion){
        if(calificacion>100 || calificacion<0) {
            System.out.println("calificacion invalida");
            return;
        }
        this.clalificacion = calificacion;
    }

    public boolean aprobado(){
        return this.clalificacion>=MINIMUM_GRADE;
    }
}
