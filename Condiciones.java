import java.util.Scanner;

public class Condiciones {    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Integer numero;
        System.out.println("Ingrese su edad para ingresar");
        numero = scanner.nextInt();
         System.out.println("Tiene entrada?");
        boolean entrada = scanner.nextBoolean();
        if(numero >= 18 & entrada == true){          
           
                System.out.println("Puede ingresar");
        }         
        System.out.println("Fin del programa");
    }
}
