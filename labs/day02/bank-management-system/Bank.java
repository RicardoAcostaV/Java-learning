public class Bank {
    private String name;
    
    public Bank(String name){
        this.name = name;
    }
    public BankAccount openAccount(Customer owner){
        if(owner == null){
            return null;
        }
        BankAccount nAccount = new BankAccount(owner);
        return  nAccount;
    }
    public boolean transfer(BankAccount from, BankAccount to, long amount){
        if(from.getOwner() == null && to.getOwner() == null){
            return  false;
        }
        if(amount <= 0){
            return false;
        }
        if(from.withdraw(amount)){
            if(to.deposit(amount)){
                return true;
            }
            else return false;
        }
        else return false;
        
        
    }
}
