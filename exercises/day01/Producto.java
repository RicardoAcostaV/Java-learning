public class Producto {
    private int id;
    private String nombre;
    private  int precio;
    
    public Producto(int id, String nombre, int precio){
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;

    }

    public String getNombre(){
        return  nombre;
    }
    public int GetPrecio(){
        return precio;
    }
    public void setPrecio(int precio){
        if(precio > 0){
            this.precio = precio;
        }
    }
    public void mostrar(){
        System.out.println("ID "+ id);
        System.out.println("Nombre "+ nombre);
        System.out.println("Precio $"+ precio);
        
    }
}
