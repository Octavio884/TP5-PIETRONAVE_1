import java.util.Scanner;


public class Ejercicio11 {

    public static void main(String[] args) {
        
         Scanner lector = new Scanner(System.in);

        System.out.println("     Elija la opcion       ");
        System.out.println("--------------------------");
        System.out.println("1 = Sumar matrices");
        System.out.println("2 = Restar matrices");
        System.out.println("3 = Multiplicar matrices");
        System.out.println("--------------------------");

        int opcion = lector.nextInt();

        System.out.print("Ingresar la cantidad de filas y columnas: ");
        int num = lector.nextInt();

        int[][] A = new int[num][num];
        int[][] B = new int[num][num];
        int[][] C = new int[num][num];

        
        for (int i = 0; i < num; i++) {
            for (int j = 0; j < num; j++) {

                System.out.print("(A) Ingrese el elemento [" + i + "][" + j + "]: ");
                A[i][j] = lector.nextInt();
            }
        }

        
        for (int i = 0; i < num; i++) {
            for (int j = 0; j < num; j++) {

                System.out.print("(B) Ingrese el elemento [" + i + "][" + j + "]: ");
                B[i][j] = lector.nextInt();
            }
        }

        switch (opcion) {

            case 1:

               
                for (int i = 0; i < num; i++) {
                    for (int j = 0; j < num; j++) {

                        C[i][j] = A[i][j] + B[i][j];
                    }
                }

                break;

            case 2:


                for (int i = 0; i < num; i++) {
                    for (int j = 0; j < num; j++) {

                        C[i][j] = A[i][j] - B[i][j];
                    }
                }

                break;

            case 3:

                
                for (int i = 0; i < num; i++) {

                    for (int j = 0; j < num; j++) {

                        C[i][j] = 0;

                        for (int k = 0; k < num; k++) {

                            C[i][j] += A[i][k] * B[k][j];
                        }
                    }
                }

                break;

            default:
                System.out.println("Opción inválida.");
        }

    
        System.out.println("\nResultado:");
        mostrarMatriz(C);

        lector.close();
    }

    
    public static void mostrarMatriz(int[][] matriz) {

        for (int i = 0; i < matriz.length; i++) {

            for (int j = 0; j < matriz[i].length; j++) {

                System.out.print(matriz[i][j] + "\t");
            }

            System.out.println();
        }
    }
    
}