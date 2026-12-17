public class BankAccount {
    private String titular;
    private int numeroCuenta;
    private Double saldo;

    public BankAccount(String titular, int numeroCuenta, Double saldo){
        this.titular = titular;
        this. numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    public void depositar(Double monto){
        if(monto>0)
            saldo = saldo+monto;
    }

    public void retirar(Double monto){
        if(monto<0 || monto>saldo)
            return;
        saldo = saldo-monto;
    }

    public Double getSaldo() {
        return saldo;
    }
}
