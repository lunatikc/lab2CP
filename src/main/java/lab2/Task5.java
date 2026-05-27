package lab2;
import java.util.Scanner;


public class Task5 {
    public static void run() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть n: ");
        while (!scanner.hasNextDouble()) {
            System.out.println("Помилка: введіть число");
            scanner.next();
        }
        int n = scanner.nextInt();
        for (int i = n; i >= 1; i--) {
            System.out.print(i + " ");

        }
    }
}
