import java.util.Scanner;
public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        String[][] empleados = new String[4][3];
        for (int i = 0; i < 4; i++) {
            System.out.print("Nombre: ");
            empleados[i][0] = lector.nextLine();
            System.out.print("Edad: ");
            empleados[i][1] = lector.nextLine();
            System.out.print("Sueldo: ");
            empleados[i][2] = lector.nextLine();
            System.out.println();
        }
        System.out.println("");
        System.out.println("Nombre " + "Edad " + "Sueldo ");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++)
            {
                System.out.print("[ "+  empleados[i][j]  +"]");
            }
            System.out.println();
        }
    }
}