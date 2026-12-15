
public class Triangle extends Shape{

    private final double base;
    private final double altura;
    public Triangle(String color, double base, double altura){
        
        super(color);
        this.base = base;
        this.altura = altura;

    }
    @Override
    public double getArea(){
        return base * altura * 0.5;
    }

}

