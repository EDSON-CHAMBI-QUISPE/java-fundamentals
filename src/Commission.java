public class Commission extends Employee{

    private double salarioBase;
    private double ventas;
    private double comision;

    public Commission(String id, String nombre, double salarioBase, double ventas, double comision){
        super(id, nombre);
        this.salarioBase = super.validarSalario(salarioBase);
        comision = super.validarSalario(comision);
        if(comision<0 || comision>100)
            throw new IllegalArgumentException("comision no valida");
        this.comision = comision;
        this.ventas = super.validarSalario(ventas);
    }

    @Override
    public double calcularSalario() {
        return salarioBase + ventas*(comision/100);
    }

    @Override
    public String toString() {
        return "Commission{" +
                "comision=" + comision +
                ", salarioBase=" + salarioBase +
                ", ventas=" + ventas + super.toString() +
                '}';
    }
}
