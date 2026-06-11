import java.util.Scanner;
public class Ejercicio5 {
    public static void main(String[] args) {

        Scanner lector = new Scanner(System.in);

        String[][] matriz = new String[3][3];
        
        for (int i = 0; i < 3; i++) {
            System.out.println("Matriz " + (i + 1));
            for (int j = 0; j < 3; j++) {
               
                if (j % 2 == 0) {
                    System.out.print("Ingrese un nombre: ");
                    matriz[i][j] = lector.next();
                }
                else {
                    System.out.print("Ingrese un numero: ");
                    matriz[i][j] = lector.next();
                }
            }
        }
        System.out.println("Matriz:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j ++) {
                System.out.print(  "[ "+ matriz[i][j] + " ] ");
            }
            System.out.println();
        }
    }
}
