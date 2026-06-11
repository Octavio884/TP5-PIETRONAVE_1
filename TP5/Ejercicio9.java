import java.util.Scanner;
public class Ejercicio9 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

       
        System.out.print("Ingrese la cantidad de filas: ");
        int filas = sc.nextInt();

        int[][] matriz = new int[filas][3];

        for (int i = 0; i < filas; i++) {

            System.out.print("Ingrese un numero para la columna 1: ");
            matriz[i][0] = sc.nextInt();

            System.out.print("Ingrese un numero para la columna 2: ");
            matriz[i][1] = sc.nextInt();

            matriz[i][2] = matriz[i][0] + matriz[i][1];
        }
        System.out.println("\nMatriz resultante:");
        System.out.println("C_1\tC_2\tSuma_Total");
        
        for (int i = 0; i < filas; i++) {
            System.out.println(matriz[i][0] + "\t"+ matriz[i][1] + "\t" + matriz[i][2]);
           
            }
        
       
        
        
        
    }
    
}