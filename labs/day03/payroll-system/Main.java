
import java.util.ArrayList;
import java.util.Scanner;

public  class Main{
    public static void main(String[] args) {
        ArrayList<Employee>employees;
        Payroll nomina = new Payroll();
        Scanner input = new Scanner(System.in);
        int op = -1;
        do { 
            System.out.println("0.Salir");
            System.out.println("1.Registrar empleado de tiempo completo");
            System.out.println("2.Registrar empleado pagado por horas");
            System.out.println("3.Registrar empleado pagado por comision");
            System.out.println("4.Buscar empleados");
            System.out.println("5.Eliminar empleado");
            System.out.println("6.Mostrar empleados");
            System.out.println("7.Calcular nomina total");
            op = input.nextInt();
            String teclado;
            switch (op) {
                case 1:
                    int id;
                    System.out.println("Ingresa el id: ");
                    id = input.nextInt();
                    String nombre;
                    teclado = input.nextLine();
                    System.out.println("Ingresa el nombre: ");
                    nombre = input.nextLine();
                    double salario;
                    System.out.println("Ingresa el salario");
                    salario = input.nextDouble();
                    FullTimeEmployee nuevo = new FullTimeEmployee(id,nombre,salario);
                    nomina.addEmpleado(nuevo);
                    break;
                case 2:
                    int id1;
                    System.out.println("Ingresa el id: ");
                    id1 = input.nextInt();
                    String nombre1;
                    teclado = input.nextLine();
                    System.out.println("Ingresa el nombre: ");
                    nombre1 = input.nextLine();
                    int horas;
                    System.out.println("Ingresa las horas trabajadas");
                    horas = input.nextInt();
                    double rate;
                    System.err.println("Ingresa el pago por hora");
                    rate = input.nextDouble();
                    HourlyEmployee nuevo1 = new HourlyEmployee(id1,nombre1,horas,rate);
                    nomina.addEmpleado(nuevo1);
                    break;
                case 3:

                    int id2;
                    System.out.println("Ingresa el id: ");
                    id2 = input.nextInt();
                    
                    String nombre2;
                    teclado = input.nextLine();
                    System.out.println("Ingresa el nombre: ");
                    nombre2 = input.nextLine();
                    int ventas;
                    System.out.println("Ingresa las ventas");
                    ventas = input.nextInt();
                    double comision;
                    System.out.println("Ingresa el porcentaje de comision");
                    comision = input.nextDouble();
                    CommissionEmployee nuevo2 = new CommissionEmployee(id2,nombre2,ventas,comision);
                    nomina.addEmpleado(nuevo2);
                    break;
                case 4:
                    int id3;
                    System.out.println("Ingresa el id a buscar");
                    id3 = input.nextInt();
                    Employee encontrado = nomina.findEmpleado(id3);
                    if(encontrado != null){
                        System.out.println("Empleado encontrado: " + encontrado.getName() + " " + encontrado.getId());
                    }
                    else{
                        System.out.println("No encontrado");
                    }
                    break;
                case 5:

                    int id4;
                    System.out.println("Ingresa el id a buscar");
                    id4 = input.nextInt();
                    boolean res = nomina.removeEmpleado(id4);
                    if(res) System.out.println("Eliminado");
                    else{ System.out.println("Error");}
                    break;
                case 6:
                    employees = nomina.getEmployees();
                    for(Employee e : employees){
                        System.out.println("----------------");
                        System.out.println("Nombre: "+e.getName());
                        System.out.println("Id: "+e.getId());
                    }
                    break;
                case 7:
                    System.out.println("Nomina total: " + nomina.getNominaTotal());
                    break;
                case 0:
                    break;
                default:
                    break;
            }



        } while (op != 0);

    }
}