public class Rectangulo extends Figura{

    private double a;
    private double b;

    public Rectangulo(String nombre, String color, double a, double b){
        super(nombre,color);
        this.a = super.validarNumero(a);
        this.b = super.validarNumero(b);
    }

    @Override
    public double calcularArea(){
        return a*b;
    }

    @Override
    public double calcularPerimetro(){
        return 2*(a+b);
    }

    @Override
    public String toString() {
        return "Rectangulo{" +
                "a=" + a +
                ", b=" + b + super.toString() +
                '}';
    }
}
