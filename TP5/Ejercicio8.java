import java.util.Scanner;
public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        
     
        System.out.print("Ingresa una frase: ");
        String frase = lector.nextLine();
        
        String patron =("\\\s");
        
        String [] array = frase.split(patron);
        
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i] + " ---> " + "\t\t" + array[i].length());
           
            }

    }
    
}
