package dia_4;

public interface PaymentMethod {

    boolean pay(double importe);

    static double validarImporte(double importe){
        if(Double.isNaN(importe) || Double.isInfinite(importe) || importe<=0)
            throw new IllegalArgumentException("importe no valido");
        return importe;
    }
}
