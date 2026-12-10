
import java.util.HashMap;
import java.util.Map;
public class ContactManagerHashMap{
    private static int countContact;
    private HashMap<Integer, Contact> ContactsHM;

    public ContactManagerHashMap(){
        ContactsHM = new HashMap<>();
        countContact = 0;
    }

    public void agregarContactoHM(int id, String nombre, String telefono){
        Contact nuevo = new Contact(nombre, id, telefono);
        ContactsHM.put(countContact, nuevo);
        countContact ++ ;
    }
    public int buscarContactoHM(int id){
        for (Map.Entry<Integer,Contact> c : ContactsHM.entrySet()){
            if(c.getValue().getId() == id){
                return c.getKey();
            }
        }
        return -1;
    }
    public void eliminarContactoHM(int id){
        
            ContactsHM.remove(id);
            
       
    }
    public Contact getContact(int key){
        return ContactsHM.get(key);
    }
    public void printContactsHM(){
        for (Map.Entry<Integer, Contact> en : ContactsHM.entrySet()) {
            int key = en.getKey();
            Contact val = en.getValue();
            System.out.println("====Contacto #" + key + "=====");
            System.out.println("ID: " + val.getId());
            System.out.println("Nombre: " + val.getNombre());
            System.out.println("Telefono: " + val.getTelefono() + "%n");


        }
    }
    public int countContactsHM(){
        return countContact;
    }
}