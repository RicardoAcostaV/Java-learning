public class Car {
    private String marca;
    private String modelo;
    private Engine motor;
    private int velocidad;    

    public Car(){
        marca = "Unknow";
        modelo = "Unknow";
        motor = new Engine(10);
        velocidad = 0;
    }

    public Car(String marca, String modelo, Engine motor){
        this.marca = marca; 
        this.modelo = modelo;
        this.motor = motor;
        velocidad = 0;

    }
    public boolean encender(){
        return motor.encender();
    }
    public boolean apagar(){
        if(motor.apagar()){
            return true;
        }
        return false;
    }
    public void acelerar(){
        velocidad += 5 * (motor.getPotencia()) * 0.10;
    }
    public void frenar(){
        if(velocidad > 0){
            velocidad -=5;
        }
        
    }
    public int getVelocidad(){
        return velocidad;
    }
    public boolean estado(){
        return motor.getEstado();
    }
}
