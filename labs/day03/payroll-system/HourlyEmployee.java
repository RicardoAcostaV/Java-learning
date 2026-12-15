public class HourlyEmployee extends Employee{
    private final int hours;
    private final double hourlyRate;
    public HourlyEmployee(int id, String name, int hours, double hourlyRate){
        super(id,name);
        if(hours < 0 || !Double.isFinite(hourlyRate)||hourlyRate <= 0){
            throw new IllegalArgumentException("Datos invalidos");
        }
        this.hours = hours;
        this.hourlyRate = hourlyRate;
    }
    @Override
    public double calculateSalary(){
        return hours *hourlyRate;
    }
}