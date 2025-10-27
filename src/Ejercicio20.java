import java.util.Scanner;

public class Ejercicio20 {
    public static void main(String[] args) throws Exception {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Introduce la altura de la piramide ");
            int altura = sc.nextInt();

            for (int i = 1; i <= altura; i++) {
                
                for (int j = 1; j <= altura - i; j++) {
                    System.out.print(" ");

                }
                for (int k = 1; k <= (2 * i - 1); k++) {
                     if (k == 1 || k == (2 * i - 1) || i == altura) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
            
            sc.close();
        }
    }
}