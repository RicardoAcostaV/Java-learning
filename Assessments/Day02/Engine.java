public class Engine{
    private int potencia;
    private boolean  estado;

    public Engine(int potencia){
        this.potencia = potencia;
        this.estado = false;
    }
    
    public boolean encender(){
        estado = true;
        return true;
    }
    public boolean apagar(){
        estado =false;
        return false;
        
    }

    public boolean getEstado(){
        return estado;
    }
    public int getPotencia(){
        return potencia;
    }

}