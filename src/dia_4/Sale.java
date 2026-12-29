package dia_4;

public class Sale {

    private String id;
    private double importe;
    private boolean pagado = false;
    private PaymentMethod paymentMethod;

    public Sale(String id, double importe, PaymentMethod paymentMethod){
        if(id==null || id.isBlank())
            throw new IllegalArgumentException("id no valido");
        this.id = id;
        this.importe = PaymentMethod.validarImporte(importe);
        if(paymentMethod==null)
            throw new IllegalArgumentException("el metodo de pago no puede ser null");
        this.paymentMethod = paymentMethod;
    }

    public boolean pay() {
        if (!pagado) {
            this.pagado = this.paymentMethod.pay(this.importe);
            return pagado;
        }
        System.out.println("venta ya pagada");
        return false;
    }
}
