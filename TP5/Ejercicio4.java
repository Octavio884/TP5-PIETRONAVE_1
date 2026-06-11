import java.util.Scanner;
public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de filas : ");
        int filas = lector.nextInt();
        System.out.print("Ingrese la cantidad de columnas: ");
        int columnas = lector.nextInt();
         String matriz[][] = new String[filas][columnas];
        lector.nextLine(); 
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (i == 0)  {
                    System.out.print("Ingrese un nombre para [" + i + "][" + j + "]: ");
                    matriz[i][j] = lector.nextLine();
                }
                else if (i == 1) {
                    System.out.print("Ingrese un numero para [" + i + "][" + j + "]: ");
                    matriz[i][j] = lector.nextLine();
                }
                else {
                    System.out.print("Ingrese un dato para [" + i + "][" + j + "]: ");
                    matriz[i][j] = lector.nextLine();
                }
            }
        }
        System.out.println("Matriz ingresada :");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print("[" + matriz[i][j] + "] ");
            }
            System.out.println();
        }
        
    }
    }