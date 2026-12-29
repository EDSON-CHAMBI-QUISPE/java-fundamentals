public abstract class Figura {

    protected String nombre;
    protected String color;

    public Figura(String nombre, String color){
        if(nombre==null || nombre.isBlank()){
            throw new IllegalArgumentException("nombre no valido");
        }
        if(color==null || color.isBlank()){
            throw new IllegalArgumentException("color no valido");
        }
        this.nombre = nombre;
        this.color = color;
    }

    protected double validarNumero(double numero){
        if(Double.isNaN(numero) || Double.isInfinite(numero) || numero<=0)
            throw new IllegalArgumentException("numero no valido");
        return numero;
    }

    @Override
    public String toString() {
        return "Figura{" +
                "color='" + color + '\'' +
                ", nombre='" + nombre + '\'' +
                '}';
    }

    public abstract double calcularArea();

    public abstract double calcularPerimetro();

}
