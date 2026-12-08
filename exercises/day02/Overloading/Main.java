
public class Main {
    public static void main(String[] args) {
        Rectangle rec = new Rectangle();
        Rectangle cua = new Rectangle(21);
        Rectangle recDif = new Rectangle(10,21);
    
        rec.imprimeDatos();
        cua.imprimeDatos();
        recDif.imprimeDatos();

        System.out.println(rec.getArea());
        System.out.println(cua.getArea());
        System.out.println(recDif.getArea());
    }    
}
