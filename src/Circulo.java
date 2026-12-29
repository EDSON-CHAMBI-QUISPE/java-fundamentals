public class Circulo extends Figura{

    private double radio;

    public Circulo(String nombre, String color, double radio){
        super(nombre,color);
        this.radio = super.validarNumero(radio);
    }

    @Override
    public double calcularArea(){
        return Math.PI*Math.pow(radio,2);
    }

    @Override
    public double calcularPerimetro(){
        return 2*Math.PI*radio;
    }

    @Override
    public String toString() {
        return "Circulo{" +
                "radio=" + radio + super.toString() +
                '}';
    }
}
