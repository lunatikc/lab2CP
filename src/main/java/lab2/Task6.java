package lab2;
import java.util.Scanner;


public class Task6 {
    public static void run() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть n: ");

        while (true) {
            while (!scanner.hasNextInt()) {
                System.out.println("Помилка: введіть число");
                scanner.next();
            }
            int n = scanner.nextInt();
            if (n== 999) {
                System.out.println("Ви ввели 999. Программа завершена.");
                break; // Выход из цикла
            }
            System.out.println("Ви ввели: " + n);
        }
    }
}
