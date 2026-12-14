public class CommissionEmployee extends Employee{
    private int sales;
    private double rate;
    public CommissionEmployee(int id, String name, int sales, double rate){
        super(id, name);
        if(sales < 0 || rate < 0){
            throw new IllegalArgumentException("Informacion Invalida");
        }
        this.sales = sales;
        this.rate = rate;

    }
    @Override
    public double calculateSalary(){
        return sales * (rate / 100);
    }
}
