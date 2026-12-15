
import java.util.ArrayList;

public class Payroll{
    private final ArrayList<Employee> employees;
    public Payroll(){
        employees = new ArrayList<>();
    }
    public double getNominaTotal(){
        double total = 0;
        for(Employee e : employees){
            total += e.calculateSalary();
        }
        return total;
    }
    public boolean  addEmpleado(Employee employee ){
        if(employee == null || findEmpleado(employee.getId())!= null){
            return false;
        }
        employees.add(employee);
        employeCount ++;
        return true;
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

    public ArrayList<Employee> getEmployees(){
        return new ArrayList<>(this.employees);
    }


}