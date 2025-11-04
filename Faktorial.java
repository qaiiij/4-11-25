/**
 *
 * @author wahyuqaisshadwisampurno
 */
import java.util.Scanner;

public class Faktorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat positif: ");
        int n = input.nextInt();

        long hasil = faktorial(n);
        System.out.println("Faktorial dari " + n + " adalah: " + hasil);
    }

    static long faktorial(int x) {
        long hasil = 1;
        for (int i = 1; i <= x; i++) {
            hasil *= i;
        }
        
            return hasil;
    }
}
