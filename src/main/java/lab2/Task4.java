package lab2;
import java.util.Scanner;


public class Task4 {
    public static void run() {
        Scanner scanner = new Scanner(System.in);
        int n;
        System.out.print("Введіть ціле число: ");
            while (!scanner.hasNextInt()) {
                System.out.println("Помилка: введіть ціле значення");
                scanner.next();
        }
        n = scanner.nextInt();
        String result = (n > 0) ? "true" : "false";
        System.out.println("Число " + result);
    }

}
