import java.util.Scanner;

public class Main{

    
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("1.Con arrayList");
        System.out.println("2.Con HashMap");
        int aohm = input.nextInt();
        int id = 1000;
        if(aohm == 1){
            ContactManager contactos = new ContactManager();
        int op = -1;
        do { 
            System.out.println("0.Salir");
            System.out.println("1.Agregar contactos");
            System.out.println("2.Mostrar contactos");
            System.out.println("3.Eliminar contactos");
            System.out.println("4.Contar contactos");
            System.out.println("5.Buscar contactos");
            op = input.nextInt();
            switch (op) {
                case 1:
                    String teclado = input.nextLine();
                    System.out.println("Ingresa el nombre: ");
                    String nombre = input.nextLine();
                    System.out.println("Ingresa el numero: ");
                    String nmb = input.nextLine();
                    contactos.agregarContacto(id, nombre, nmb);
                    id ++;
                    break;
                case 2:
                    contactos.printContacts();
                    break;
                case 3:
                    System.out.println("Ingresa la id del contacto a eliminar");
                    int idEliminar = input.nextInt();
                    contactos.eliminarContacto(idEliminar);
                    break;
                case 4:
                    System.out.println(contactos.countContacts());
                    break;
                case 5:
                    System.out.println("Ingresa el id del contacto a buscar");
                    int idBuscar = input.nextInt();
                    Contact encontrado = contactos.buscarContacto(idBuscar);
                    if(encontrado != null) System.out.println("Encontrado" + encontrado.getNombre());
                    else System.out.println("No encontrado");
                    break;
                case 0:
                    break;
                default:
                    throw new AssertionError();
            }


            
        } while (op != 0);
        }
        else if(aohm == 2){
            ContactManagerHashMap contactosHM = new ContactManagerHashMap();
        int op = -1;
        do { 
            System.out.println("0.Salir");
            System.out.println("1.Agregar contactosHM");
            System.out.println("2.Mostrar contactosHM");
            System.out.println("3.Eliminar contactosHM");
            System.out.println("4.Contar contactosHM");
            System.out.println("5.Buscar contactosHM");
            op = input.nextInt();
            switch (op) {
                case 1:
                    String teclado = input.nextLine();
                    System.out.println("Ingresa el nombre: ");
                    String nombre = input.nextLine();
                    System.out.println("Ingresa el numero: ");
                    String nmb = input.nextLine();
                    contactosHM.agregarContactoHM(id, nombre, nmb);
                    id ++;
                    break;
                case 2:
                    contactosHM.printContactsHM();
                    break;
                case 3:
                    System.out.println("Ingresa la id del contacto a eliminar");
                    int idEliminar = input.nextInt();
                     contactosHM.eliminarContactoHM(idEliminar);
              
                    break;
                case 4:
                    System.out.println(contactosHM.countContactsHM());
                    break;
                case 5:
                    System.out.println("Ingresa el id del contacto a buscar");
                    int idBuscar = input.nextInt();
                    int encontrado = contactosHM.buscarContactoHM(idBuscar);
                    if(encontrado != -1) System.out.println("Encontrado" + contactosHM.getContact(encontrado).getNombre());
                    else System.out.println("No encontrado");
                    break;
                case 0:
                    break;
                default:
                    throw new AssertionError();
            }


            
        } while (op != 0);
        }

        
        input.close();
    }
}