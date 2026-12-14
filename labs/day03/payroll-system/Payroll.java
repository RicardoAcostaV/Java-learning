
import java.util.ArrayList;

public class Payroll{
    private final ArrayList<Employee> employees;
    private static int employeCount;
    public Payroll(){
        employees = new ArrayList<>();
        employeCount = 0;
    }
    public double getNominaTotal(){
        double total = 0;
        for(Employee e : employees){
            total += e.calculateSalary();
        }
        return total;
    }
    public void addEmpleado(Employee employee ){
        employees.add(employee);
        employeCount ++;
    }

    public Employee findEmpleado(int id){
        for(Employee e : employees){
            if(e.getId() == id){
                return e;
            }
        }
        return null;
    }
    public boolean removeEmpleado(int id){
        int i = 0;
        for(Employee e : employees){
            if(e.getId() == id){
                employees.remove(i);
                employeCount --;
                return true;
            }
            i ++;
        }
        return false;

    }
    public int getEmployeCount(){
        return employeCount;
    }
    public ArrayList<Employee> getEmployees(){
        return new ArrayList<>(this.employees);
    }


}