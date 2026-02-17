package P1;
import java.util.Scanner;
public class Percobaan2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan NIM: ");
        long NIM = sc.nextLong();
        long n = NIM - 254107020000L;
        System.out.println("n: " + n);
        System.out.print("Output: ");

        for (int i = 1; i <= n; i++) {
            if (i % 2 == 1 && i % 3 != 0) {
                System.out.print("*");
            } else if (i % 2 == 0 && i % 3 != 0) {
                if (i == 10) {
                    continue;
                } else {
                    System.out.print(i);
                }
            } else if (i%3 == 0) {
                if (i == 15) {
                    continue;
                } else {
                      System.out.print("#");
                }
            }
        }
    }
}
