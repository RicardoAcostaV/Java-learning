
public class TiicketMachine {

    private int price;
    private int balance;
    private int total;
    private int numeroBoleto;

    public TiicketMachine(int money) {
        if(money <= 0){
            throw new IllegalArgumentException(
                "El precio debe ser mayor que 0"
            );
        }
        this.price = money;
        this.balance = 0;
        this.total = 0;
        this.numeroBoleto = 1;
    }
    public int getPrice(){
        return price;
    }
    public int getBalance(){
        return  balance;
    }
    public int getTotal(){
        return total;
    }
    public void insertarDinero(int dinero){
        if(dinero < 0){
            System.out.println("Numero negativo: ERROR");
            return;
        }
        else if(dinero == 0){
            System.out.println("Ingresar numero mayor que 0");
            return;
        }
        balance+= dinero;
    }
    public void imprimeTicket(){
        if (balance >= price) {
            System.out.println("Boleto: #" + numeroBoleto);
            System.out.println("Admision individual");
            System.out.println("$" + price);
            balance -= price;
            numeroBoleto ++;
            total += price;
        }
        else{
            System.out.println("Saldo insuficiente");
        }   
    }
    public int cambio(){
        int cambio = balance;
        balance = 0;
        return cambio;

    }
    
}