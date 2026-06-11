import java.util.Scanner;
public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de filas : ");
        int filas = lector.nextInt();
        System.out.print("Ingrese la cantidad de columnas: ");
        int columnas = lector.nextInt();
        int matriz[][] = new int[filas][columnas];
        System.out.println("Ingrese los elementos de la matriz:");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = lector.nextInt();
            }
        }
        System.out.println("Matriz ingresada = ");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print("[" + matriz[i][j] + "]");
            }
            System.out.println();
        } lector.close();
    }
}