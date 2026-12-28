public class Empleado {

    private final String id;
    private String nombre;
    private double salario;
    private static int contador=0;

    public Empleado(String id, String nombre, double salario){
        this.id = id;
        this.nombre = nombre;
        if (Double.isNaN(salario) || salario<=0 || Double.isInfinite(salario))
            throw new IllegalArgumentException("salario negativo");
        this.salario = salario;
        contador ++;
    }

    public Empleado(String id, String nombre){
        this(id,nombre, 2500);
    }

    public double getSalarioAnual() {
        return salario*12;
    }

    public static int getContador() {
        return contador;
    }

    public void aumentarSalario(double porcentaje){
        if(Double.isNaN(porcentaje) || porcentaje<=0.0 || Double.isInfinite(porcentaje)){
            System.out.println("porcentaje no valido");
            return;
        }
        this.salario = this.salario + this.salario*(porcentaje/100);
    }
}
