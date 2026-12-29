public class Hourly extends Employee{

    private double horasTrabajadas;
    private double tarifa;

    public Hourly(String id, String nombre, double horasTrabajadas, double tarifa){
        super(id, nombre);
        this.horasTrabajadas = super.validarSalario(horasTrabajadas);
        this.tarifa = validarSalario(tarifa);
    }

    @Override
    public double calcularSalario() {
        return horasTrabajadas*tarifa;
    }

    @Override
    public String toString() {
        return "Hourly{" +
                "horasTrabajadas=" + horasTrabajadas +
                ", tarifa=" + tarifa + super.toString()+
                '}';
    }
}
