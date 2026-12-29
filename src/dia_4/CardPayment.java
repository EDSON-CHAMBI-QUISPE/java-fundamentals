package dia_4;

public class CardPayment implements PaymentMethod {

    private double limite;

    public CardPayment(double limite){
        this.limite = PaymentMethod.validarImporte(limite);
    }

    @Override
    public boolean pay(double importe){
        importe = PaymentMethod.validarImporte(importe);
        if(importe<=this.limite) {
            this.limite -= importe;
            return true;
        }else{
            return false;
        }
    }
}
