import java.util.Scanner;
public class Main{
    
    public static void main(String[] args) {
        Engine v8 = new Engine(80);
        Car carro = new Car("Mazda","MX5",v8);
        Scanner input = new Scanner(System.in);
        int opcion = -1;
        do { 

            System.out.println("Velocidad: " + carro.getVelocidad());
            System.out.println("Estado: " + carro.estado());

            System.out.println("0.Salir");
            System.out.println("1.Encender");
            System.out.println("2.Apagar");
            System.out.println("3.Acelerar");
            System.out.println("4.Frenar");
            opcion = input.nextInt();
            switch (opcion) {
                case 1:
                    carro.encender(); 
                    break;
                case 2:
                    carro.apagar();
                    break;
                case 3:
                    carro.acelerar();
                    break;
                case 4:
                    carro.frenar();
                    break;
                case 0:
                    break;
                default:
                    throw new AssertionError();
            }
            
        } while (opcion != 0);    
        input.close();

    }

}           