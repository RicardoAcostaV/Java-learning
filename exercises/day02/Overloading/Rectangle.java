
public class Rectangle {
    private float ancho;
    private float altura;

    public Rectangle(){
        altura = 1;
        ancho = 1;
    }
    public Rectangle(int lado){
        altura = lado;
        ancho = lado;
    }
    public Rectangle(int ancho, int altura){
        this.ancho = ancho;
        this.altura= altura;
    }
    public float getArea(){
        return ancho * altura;
    }
    public void imprimeDatos(){
        System.out.println("Alutra: "+ altura);
        System.out.println("Ancho: "+ ancho);
    }

}
