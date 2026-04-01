import java.util.Scanner;

public class IfElse {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Integer precio;
        Integer total;

        System.out.print("Ingrese el precio");

        precio = scanner.nextInt();

        if (precio > 5000){
            precio =  (precio * 80)/100;
            System.out.println("el precio con 20% de descuento es: " + precio);
        } else if (precio > 2000 ) {
            precio =  (precio * 90)/100;
            System.out.println("el precio con 20% de descuento es: " + precio);
        } else{
            System.out.println("El precio ingresado no tiene descuento: " + precio);
        }
        
    }
}