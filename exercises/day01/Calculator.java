import java.util.Scanner;

public class Calculator
{

    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        
        
        int opcion;
        do{
            System.out.println("0.Salir");
            System.out.println("1.Sumar");
            System.out.println("2.Restar");
            System.out.println("3.Multiplicar");
            System.out.println("4.Dividir");
            opcion = input.nextInt();

            double a, b;
            if (opcion != 0) {
                System.out.println("Primer numero");
                a = input.nextDouble();

                System.out.println("Segundo numero");
                b = input.nextDouble();
        
            }else{
                a = 0;
                b = 0;
            }
            
            switch (opcion) {
                case 1:
                    
                    System.out.printf("Suma: %.2f%n", a + b);
                    break;
                case 2:
                    System.out.printf("Resta: %.2f%n", a -b);
                    break;
                case 3:
                    System.out.printf("Multiplicacion: %.2f%n", a * b);
                    break;
                case 4:
                    System.out.printf("Division: %.2f%n", a / b);
                    break;
                default:
                    throw new AssertionError();
            }
            
        }while(opcion != 0);
        
        input.close();
        
    }
}