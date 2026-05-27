package lab2;
import java.util.Scanner;


public class Task3 {
    public static void run() {
        Scanner scanner = new Scanner(System.in);
        int semester;
        System.out.print("Введіть номер семестру (1-2): ");
        while (!scanner.hasNextInt()) {
            System.out.println("Помилка: введіть ціле значення");
                    scanner.next();
        }
        semester = scanner.nextInt();
        switch (semester) {
            case 1 -> System.out.println("семестр 1");
            case 2 -> System.out.println("семестр 2");
            default -> System.out.println("Помилка: невірний номер семестру");
        }
    }

}
