import java.util.Scanner;

public class Main{

    public static void main(String[] args) {
        int id = 1000;
        ContactManager contactos = new ContactManager();
        Scanner input = new Scanner(System.in);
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
        input.close();
    }
}