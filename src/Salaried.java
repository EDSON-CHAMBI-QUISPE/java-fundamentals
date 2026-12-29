public class Salaried extends Employee{

    private double salarioMensual;

    public Salaried(String nombre, String id, double salarioMensual){
        super(id,nombre);
        this.salarioMensual = super.validarSalario(salarioMensual);
    }

    @Override
    public double calcularSalario() {
        return salarioMensual;
    }

    @Override
    public String toString() {
        return "Salaried{" +
                "salarioMensual=" + salarioMensual + super.toString() +
                '}';
    }

}
