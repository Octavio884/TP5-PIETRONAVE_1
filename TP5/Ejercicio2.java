import java.util.Scanner;
public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
         int[][] matriz = new int [3][3];
         for (int i = 0; i <= 2;i++) {
            for (int j = 0; j <= 2; j++) {
                matriz[i][j]= scanner.nextInt();
        }
        }
        int i = 0;
        while(i<3){    
            int j = 0;
            while (j<3){
                System.out.print("[" + matriz[i][j] + "]");
               j++;
            }
            System.out.println();
            i++;
        }
    }
}