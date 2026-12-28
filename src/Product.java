public class Product
{
    private final String code;
    private String name;
    private Double price;
    private int qantity;
    private int stockMinimo;

    public Product(String code, String name, Double price, int qantity, int stockMinimo) {
        if(code == null || name == null)
            throw new IllegalArgumentException("no datos null");
        if(code.isBlank() || name.isBlank())
            throw new IllegalArgumentException("no datos vacios");
        this.code = code;
        this.name = name;

        if(qantity<0 || stockMinimo<0 || price<0 || Double.isInfinite(price) || Double.isNaN(price))
            throw new IllegalArgumentException("valor fuera de rango");
        this.price = price;
        this. qantity = qantity;
        this.stockMinimo = stockMinimo;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name == null || name.isBlank())throw new IllegalArgumentException("nombre vacio");
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        if(price!= null && price>0 && Double.isFinite(price))
            this.price = price;
    }

    public int getQantity() {
        return qantity;
    }

    public Double valorTotal(){
        return price*qantity;
    }

    public int getStockMinimo() {
        return stockMinimo;
    }

    @Override
    public String toString() {
        return "Product{" +
                "code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", qantity=" + qantity +
                '}';
    }

    public void agregarExistencias(int cantidad){
        if(cantidad<=0) throw new IllegalArgumentException("cantidad invalida a agragar");
        this.qantity += cantidad;
    }

    public void retirarExistencias(int cantidad){
        if(cantidad<=0 || cantidad>qantity) throw new IllegalArgumentException("cantidad invalida a retirar");
        this.qantity -= cantidad;
        if(stockBajo()) System.out.println("Stock bajo");
    }

    public boolean stockBajo(){
        return this.qantity<=stockMinimo;
    }
}
