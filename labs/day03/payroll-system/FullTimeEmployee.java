public class FullTimeEmployee extends Employee{

    private final double baseSalary;

    public FullTimeEmployee(int id, String name, double baseSalary){
        super(id, name);
        if(baseSalary <= 0){
            throw new IllegalArgumentException("Salario invalido");
        }
        this.baseSalary = baseSalary;
    }
    @Override
    public double calculateSalary(){
        return baseSalary;
    }

}