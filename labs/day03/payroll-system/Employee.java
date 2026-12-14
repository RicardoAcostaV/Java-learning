
public abstract class Employee {
    private int id;
    private String name;

    public Employee(int id, String name){
        if(id <= 0 || name == null || name.isBlank()){
            throw new IllegalArgumentException("Datos invalidos");
        }
        this.id = id;
        this.name = name;

    }
    public abstract double calculateSalary();
    public String getName(){
        return name;
    }
    public int getId(){
        return id;
    }
}
