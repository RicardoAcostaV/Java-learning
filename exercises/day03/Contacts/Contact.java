public class Contact{
    private String nombre;
    private int id;
    private String telefono;

    public Contact(){
        this("Unknow",-1,"xxxxxxxxxx");
    }
    public Contact(String nombre, int id, String telefono){
        this.nombre = nombre;
        this.id = id;
        this.telefono = telefono;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }
    

}