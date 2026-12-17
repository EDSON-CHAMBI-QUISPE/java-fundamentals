public class Product
{
    private String code;
    private String name;
    private Double price;
    private int qantity;

    public Product() {
    }

    public Product(String code, String name, Double price, int qantity) {
        this.code = code;
        this.name = name;
        this.price = (price>0)?price:0.0;
        this. qantity = (qantity>0)?qantity:0;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        if(price>=0)
            this.price = price;
    }

    public int getQantity() {
        return qantity;
    }

    public void setQantity(int qantity) {
        if(qantity>=0)
            this.qantity = qantity;
    }

    public Double valorTotal(){
        return price*qantity;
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
}
