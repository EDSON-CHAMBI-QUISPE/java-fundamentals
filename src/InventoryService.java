import java.util.ArrayList;
import java.util.Scanner;

public class InventoryService {

    public ArrayList<Product> products= new ArrayList<Product>();

    public void listarProductos(){
        for (Product product : products){
            System.out.println(product.toString());
        }
    }

    public Product buscarProducto(Scanner tc){
        System.out.println("Escribe el codigo del producto");
        String code = tc.nextLine();
        for(Product product : products){
            if(product.getCode().equals(code)){
                return product;
            }
        }
        return null;
    }
    public void valorInventario(){
        Double total = 0.0;
        for(Product product:products){
            total = product.valorTotal() + total;
        }

        System.out.println(total);
    }
}
