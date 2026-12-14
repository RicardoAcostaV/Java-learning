import java.util.ArrayList;
public class Main{
    public static void main(String[] args) {
        ArrayList <Shape> shapes = new ArrayList<>();
        shapes.add(new Rectangle("blue",10, 10 ));
        shapes.add(new Circle("red", 12));
        shapes.add(new Triangle("green", 12, 10));

        for(Shape s : shapes){
            System.out.println("Color: " + s.getColor());
            System.out.println("Area: " + s.getArea());
        }
    }

}