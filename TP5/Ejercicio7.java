import java.util.Scanner;
public class Ejercicio7 {

    public static void main(String[] args) {
        int filas, columnas;
        Scanner lector = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de filas: ");
        filas = lector.nextInt();
        
        System.out.print("Ingrese la cantidad de columnas: ");
        columnas = lector.nextInt();
        int matriz[][] = new int[filas][columnas];
      
        System.out.println("Ingrese los elementos de la matriz:");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = lector.nextInt();
            }
        }
        int suma = 0;
        int contador = 0;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if ((i + j) % 2 != 0) {
                    if (matriz[i][j] > 0) {

                        suma = suma + matriz[i][j];
                        contador++;
                    }
                }
            }
        }
        if (contador > 0) {
            double promedio = (double) suma / contador;
            System.out.println("Promedio de los elementos positivos en posiciones impares: " + promedio);
        } else {
            System.out.println("No hay elementos positivos en posiciones impares.");
        }


    }
    
}