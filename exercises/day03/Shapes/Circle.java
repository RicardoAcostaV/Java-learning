public class Circle extends Shape{
    private final double radio;
    public Circle(String color, double radio){
        super(color);
        this.radio = radio;
    }
    @Override
    public double getArea(){
        return Math.PI * radio * radio;
    }
}
