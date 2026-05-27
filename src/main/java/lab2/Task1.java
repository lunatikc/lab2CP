package lab2;
import java.util.Scanner;


public class Task1 {
    public static void run() {
        Scanner scanner = new Scanner(System.in);
        double x;
        System.out.print("Введіть x: ");
        while (!scanner.hasNextDouble()) {
            System.out.println("\n" + "Помилка: введіть дійсне число.");
                    scanner.next();
        }
        x = scanner.nextDouble();
        if (x > 10) {
            double y = x - 10;
            System.out.println("y = " + y);
        } else {
            System.out.println("Умова x > 10 не виконується");
        }
    }

}
