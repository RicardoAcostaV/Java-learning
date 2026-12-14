
public class Rectangle extends Shape{
    private final double alto;
    private final double ancho;
    public Rectangle(String color, double alto, double ancho){
        super(color);
        this.alto = alto;
        this.ancho = ancho;
    }

    @Override
    public double getArea(){
        return alto * ancho;
    }
    
}
