public class BankAccount{
    private final int accountNumber;
    private Customer owner;
    private long balance;
    private static int accountCount;

    public BankAccount(Customer owner){
        if(owner == null){
            throw new IllegalArgumentException("Invalid customer");  
        }
            accountCount++;
            accountNumber = 1000 + accountCount;
            this.owner = owner;
            this.balance =   0;
    }
    public boolean deposit(long amount){
        if(amount <= 0 ){
            return false;
        }
        balance += amount;
        return true;
    }
    public boolean withdraw(long amount){
        if(amount > balance || amount <=0){
            return false;
        }
        balance-=amount;
        return true;
    }
    public int getAccountNumber(){
        return accountNumber;
    }
    public long getBalance(){
        return balance;
    }
    public Customer getOwner(){
        return owner;
    }
    public int getAccountCount(){
        return accountCount;
    }


}
