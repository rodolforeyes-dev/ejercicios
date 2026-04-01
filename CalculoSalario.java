import java.util.Scanner;

public class CalculoSalario {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final Integer VALORHORA = 25;
        final Integer valorHoraExtra = 35;
        Integer salario;
        Integer horas;
        Integer horasExtras;

        System.out.println("Ingrese la cantidad de horas trabajadas");
        horas = scanner.nextInt();        
        System.out.println("Trabajo horas extras? si/no");
        String extras = scanner.next();
        


        if(extras.equalsIgnoreCase("si")){
            System.out.println("Cuantas horas extras trabajo?");
            horasExtras = scanner.nextInt();
            salario = horas * VALORHORA + horasExtras * valorHoraExtra;
            System.out.println("Su salario es: " + salario);
        }else{
        salario = horas *VALORHORA;
         System.out.println("Su salario es: " + salario);       
        }
    }
    
}
