public class Triangulo extends Figura{

    private double a;
    private double b;
    private double c;

    public Triangulo(String nombre, String color, double a, double b, double c){
        super(nombre, color);
        super.validarNumero(a);
        super.validarNumero(b);
        super.validarNumero(c);
        if(!validarTriangulo(a,b,c))
            throw new IllegalArgumentException("triangulo invalido");
        this.a = a;
        this.b = b;
        this.c = c;
    }

    private boolean validarTriangulo(double a, double b, double c){
        return a+b>c && b+c>a && a+c>b;
    }

    @Override
    public double calcularArea(){
        double s = (a + b + c)/2;
        return Math.sqrt(s*(s-a)*(s-b)*(s-c));
    }

    @Override
    public double calcularPerimetro(){
        return a + b + c;
    }

    @Override
    public String toString() {
        return "Triangulo{" +
                "a=" + a +
                ", b=" + b +
                ", c=" + c + super.toString() +
                '}';
    }
}
