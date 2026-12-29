import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main{

    public int[] grades = {75, 45, 90, 60, 35, 82, 100, 51};
    public ArrayList<Product> products= new ArrayList<Product>();

    public static void main(String []args){
        System.out.println("Day 1 - Software Engineering ");
        Scanner tc = new Scanner(System.in);

        Main main = new Main();
        main.excercise1(tc);
        main.excercise2();

        Product excercise3 = new Product("2rSDA","producto 1", 100.5,10,2);
        System.out.println(excercise3.valorTotal());

        main.inventaario(tc);
    }

    public void inventaario(Scanner tc){
        System.out.println("=========================");
        System.out.println("INVENTORY SYSTEM");
        System.out.println("=========================");
        int opcion = -1;
        while(opcion !=0 ) {
            System.out.println(" [1] List products\n [2] Search product by code\n [3] Calculate inventory value\n [0] Exit\nSelect an option:");
            opcion = tc.nextInt();
            switch (opcion){
                case 1: listarProductos();break;
                case 2: buscarProducto(tc);break;
                case 3: valorInventario();break;
                case 0: break;
                default: System.out.println("None");break;
            }
        }
    }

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
    public void excercise2(){
        int pased = 0;
        int max = 0;
        int min = 100;
        int total = 0;
        for(int i=0;i<grades.length;i++){
            total =total + grades[i];
            if(grades[i]>=51)
                pased ++;
            if(grades[i]>max)
                max = grades[i];
            if (grades[i]<min)
                min = grades[i];
        }
        System.out.println("Promedio : " + (total+0.0)/grades.length);
        System.out.println("Max : " + max + "\nMin : " + min);
        System.out.println("Aprobados : " + pased + "\nReprobados : " + (grades.length - pased));
        Double pct = ((pased+0.0)/grades.length)*100;
        System.out.println("Porcentaje de aprobados : " + pct);
    }

    public void excercise1(Scanner tc){
        System.out.println(" [1] suma/resta(poner en negativo el numero que se desee restar)\n [2] multiplicacion\n [3] Division\n [0] Ninguna");
        try{
            int opcion = tc.nextInt();
            switch (opcion){
                case 1: sumar(obtenerNumeros(tc));break;
                case 2: multiplicar(obtenerNumeros(tc));break;
                case 3: dividir(obtenerNumeros(tc));break;
                case 0: System.out.println("Adios");break;
                default: System.out.println("Opcion no disponible");break;
            }
        }catch (NumberFormatException e){
            System.out.println("Solo se aceptan numeros enteros");
        }
    }

    public int [] obtenerNumeros(Scanner tc){
        System.out.println("Ingrese el primer numero");
        int a = tc.nextInt();
        System.out.println("Ingrese el segundo numero");
        int b = tc.nextInt();
        int [] numeros = {a,b};
        return numeros;
    }

    public void sumar(int numeros []){
        System.out.println(numeros[0] + numeros[1]);
    }

    public void multiplicar(int numeros []){
        System.out.println(numeros[0]*numeros[1]);
    }

    public void dividir(int numeros []){
        if(numeros[1]==0){
            System.out.println("Division no posible por 0 ");
            return;
        }
        System.out.println((numeros[0]+0.0)/numeros[1]);
    }

    public boolean containsDuplicate(int[] nums) {
        if(nums.length<2) return false;
        for(int i = 0;i<nums.length-1;i++){
            for(int j = i+1;j<nums.length;j++){
                if(nums[i] == nums[j])
                    return true;
            }
        }
        return false;
    }

    public void recorrerFiguras(ArrayList<Figura> figuras){
        for (int i = 0; i<figuras.size();i++){
            System.out.println(figuras.get(i).toString() + figuras.get(i).calcularArea() + figuras.get(i).calcularPerimetro());
        }
    }

    public void recorrerEmpleados(ArrayList<Employee> empleados){
        double total = 0.0;
        for(int i = 0; i<empleados.size();i++){
            System.out.println(empleados.get(i).toString());
            total += empleados.get(i).calcularSalario();
        }

        System.out.println(total);
    }

    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length())return false;
        for(int i = 0; i<s.length();i++){
            char a = s.charAt(i);
            for(int j = 0; j<t.length();j++){
                if(a==t.charAt(j))
                    t = t.substring(0,j)+t.substring(j+1);
            }
        }
        return t.isEmpty();
    }
}