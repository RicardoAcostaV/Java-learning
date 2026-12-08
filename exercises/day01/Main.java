public class Main {
    public static void main(String[] args) {
        Producto p1 = new Producto(1,"Clasica", 84);
        Producto p2 = new Producto(2, "Doble", 120);
        p1.mostrar();
        p2.mostrar();
        p1.setPrecio(90);
        System.out.println(p1.GetPrecio());
        System.out.println(p2.GetPrecio());
    }
}
