
public class Customer {
    private int id;
    private String name;
    
    public Customer(){
        this(-1,"Unknow");

    }
    public Customer(int id, String name){
        this.id = id;
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public int getId(){
        return id;
    }
    
}
