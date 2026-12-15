
import java.util.ArrayList;

public class ContactManager{
        private ArrayList<Contact> contacts;

        public ContactManager(){
            contacts = new ArrayList<>();
        }

        public void agregarContacto(int id, String nombre, String nmb){
            Contact nuevo = new Contact(nombre,id,nmb);
            contacts.add(nuevo);
        }
        public Contact buscarContacto(int id){
            for (Contact c: contacts) {
                if(c.getId() == id){
                    return c;
                }
            }
            return null;
        }
        public boolean eliminarContacto(int id){
            Contact res = buscarContacto(id);
            if(res == null) return false;
            contacts.remove(res);
            return true;
        }
        public void printContacts(){
            int i = 0;
            for (Contact elem : contacts) {
                System.out.println("Contacto #" + i);
                System.out.println("Nombre:" + elem.getNombre());
                System.out.println("ID: " + elem.getId());
                System.out.println("Telefono: " + elem.getTelefono());
                i ++;
                
            }
        }

        public int countContacts(){
            return contacts.size();
        }
}
