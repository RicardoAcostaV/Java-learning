import java.util.Scanner;

public class Main{

    public static void main(String[] args) {
        TiicketMachine tm1 = new TiicketMachine(25);
        Scanner input = new  Scanner(System.in);
        int opcion;
        do { 
            opcion = -1;
            System.out.println("Precio del boleto: $" + tm1.getPrice());
            System.out.println("Saldo: $" + tm1.getBalance());

            System.out.println("0.Salir");
            System.out.println("1.Introducir dinero");
            System.out.println("2.Devolver saldo");
            System.out.println("3.Emitir boleto");
            if(!input.hasNextInt()){
            System.out.println("Ingresa un numero entero");
            input.next();
            continue;
}

            opcion = input.nextInt();

            switch (opcion) {
                case 0:
                    System.out.println("Saliendo");
                    break;
                case 1:
                    int a = -1;
                    System.out.println("Cantidad: ");
                    if(!input.hasNextInt()){
                    System.out.println("Ingresa un numero entero");
                    input.next();
                    continue;
                    }
                    a = input.nextInt();
                    tm1.insertarDinero(a);
                    
                    break;
                case 2:
                    int cambio = tm1.cambio();
                    System.out.println("Saldo devuelto: $"+cambio);

                    break;
                case 3:
                    tm1.imprimeTicket();
                    break;
                    default:
                    System.out.println("Opcion invalida");
                    break;
            }

        } while (opcion != 0);
        input.close();
    }

}