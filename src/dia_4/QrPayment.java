package dia_4;

public class QrPayment implements PaymentMethod{

    private double saldoDisponible;
    private boolean habilitada;

    public QrPayment(double saldoDisponible, boolean habilitada){
        this.saldoDisponible = PaymentMethod.validarImporte(saldoDisponible);
        this.habilitada = habilitada;
    }

    @Override
    public boolean pay(double importe) {
        importe = PaymentMethod.validarImporte(importe);
        if(this.saldoDisponible>=importe && habilitada){
            this.saldoDisponible -= importe;
            return true;
        }else{
            return false;
        }
    }
}
