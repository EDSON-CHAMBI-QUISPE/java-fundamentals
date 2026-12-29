package dia_4;

public class CashPayment implements PaymentMethod{

    private double importeRecibido;
    private double cambio;

    public CashPayment(double importeRecibido){
        this.importeRecibido = PaymentMethod.validarImporte(importeRecibido);
    }

    @Override
    public boolean pay(double importe){
        importe = PaymentMethod.validarImporte(importe);
        if(importe<=importeRecibido){
            this.cambio = this.importeRecibido-importe;
            System.out.println(this.cambio);
            return true;
        }else{
            return false;
        }
    }

    public double cambio(){
        return cambio;
    }
}
