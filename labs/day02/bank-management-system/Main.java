import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Bank mibank = new Bank("MiBank");
        Customer Saul = new Customer(01,"Saul");
        Customer Paola = new Customer(02, "Paola");
        BankAccount cuentaPaola = mibank.openAccount(Paola);
        BankAccount cuentaSaul = mibank.openAccount(Saul);


       
        Scanner input = new Scanner(System.in);
        int opcion = -1;
       do { 
            System.out.println("0.Salir");   
            System.out.println("1.Consultar cuentas");
            System.out.println("2.Depositar");
            System.out.println("3.Retirar");
            System.out.println("4.Transferir");
            System.out.println("5.Consultar cuentas creadas");
            opcion = input.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Nombre: " + Saul.getName() + " ID: " + Saul.getId() + " Saldo: $" + cuentaSaul.getBalance() + " #" + cuentaSaul.getAccountNumber());
                    System.out.println("Nombre: " + Paola.getName() + " ID: " + Paola.getId() + " Saldo: $" + cuentaPaola.getBalance() + " #" + cuentaPaola.getAccountNumber());
                    break;
                case 2:
                    System.out.println("1.Cuenta de Saul");
                    System.out.println("2.Cuenta de Paola");
                    int sec = input.nextInt();
                    System.out.println("Ingresa el monto: ");
                    long monto = input.nextLong();
                    if(sec == 1){
                        if(cuentaSaul.deposit(monto)){
                            System.out.println("$" + monto + "depositado correctamente");
                        }
                        else{
                            System.out.println("Ingresa una cantidad valida");
                        }
                    }
                    else if(sec == 2){
                        if(cuentaPaola.deposit(monto)){
                            System.out.println("$" + monto + "depositado correctamente");
                        }
                        else{
                            System.out.println("Ingresa una cantidad valida");
                        }
                    }
                    break;
                case 3:
                    System.out.println("1.Cuenta de Saul");
                    System.out.println("2.Cuenta de Paola");
                    int secs = input.nextInt();
                    System.out.println("Ingresa el monto a retirar: ");
                    long retiro = input.nextLong();
                    if(secs == 1){
                        if(cuentaSaul.withdraw(retiro)){
                            System.out.println("$" + retiro + "retirado correctamente");
                        }
                        else{
                            System.out.println("Error: ingresa una cantidad valida");
                        }
                    }
                    else if(secs == 2){
                        if(cuentaPaola.withdraw(retiro)){
                                System.out.println("$" + retiro + "retirado correctamente");
                        }
                        else{
                                System.out.println("Error: ingrese una cantidad valida");
                        }
                        
                    }
                    break;
                case 4:
                    System.out.println("1.Transferir de Saul a Paola");
                    System.out.println("1.Transferir de Paola a Saul");
                    int fromto = input.nextInt();
                    System.out.println("Ingresa el monto: ");
                    long montos = input.nextLong();
                    if(fromto == 1){
                        if(mibank.transfer(cuentaSaul, cuentaPaola, montos)){
                            System.out.println("Transferencia correcta: se transfirio $" + montos + " de Saul a Paola");
                        }
                        else{
                            System.err.println("ERROR");
                        }
                    }
                    else if(fromto == 2){
                        if(mibank.transfer(cuentaPaola, cuentaSaul, montos)){
                            System.out.println("Transferencia correcta: se transfirio $" + montos + " de Paola a Saul");
                        }
                        else{
                            System.err.println("ERROR");
                        }                    }
                    
                case 5:
                    System.out.println("Cuentas creadas: " + cuentaPaola.getAccountCount());
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    throw new AssertionError();
            }

       } while (opcion !=0); 

        input.close();
    }
    
}
