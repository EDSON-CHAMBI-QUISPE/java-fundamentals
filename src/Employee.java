public abstract class Employee {

    protected final String id;
    protected String nombre;

    public Employee(String id, String nombre){
        if(id==null || id.isBlank())
            throw new IllegalArgumentException("id no valido");
        if(nombre==null || nombre.isBlank())
            throw new IllegalArgumentException("nombre no valido");
        this.id = id;
        this.nombre = nombre;
    }

    protected double validarSalario(double salario){
        if(Double.isNaN(salario) || Double.isInfinite(salario) || salario <0)
            throw new IllegalArgumentException("numero no valido");
        return salario;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                '}';
    }

    public abstract double calcularSalario();
}
