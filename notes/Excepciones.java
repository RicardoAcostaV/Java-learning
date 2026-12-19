public class Excepciones {

    public static void main(String[] args) {
        
        try {
           int resultado = 3/0;  
            
        } catch (Exception e) {
            System.out.println("No se puede dividir por cero");
        }

        int edades[] = {15,12,23,32,342,42};
        try{
        System.out.println("La edad de la pos 4 es: " + edades [6]);
        } catch(Exception e){
            System.out.println("Estas fuera del rango");
        }
    }

}
