package lab2;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n===== LAB 2 : Variant 14 =====");
            System.out.println("1 - Task 1");
            System.out.println("2 - Task 2");
            System.out.println("3 - Task 3");
            System.out.println("4 - Task 4");
            System.out.println("5 - Task 5");
            System.out.println("6 - Task 6");
            System.out.println("0 - Exit");
            System.out.print("Введіть номер завдання: ");
            while (!scanner.hasNextInt()) {
                System.out.println("\n" + "Помилка: введено ціле число");
                        scanner.next();
            }
            choice = scanner.nextInt();
            switch (choice) {
                case 1 -> Task1.run();
                case 2 -> Task2.run();
                case 3 -> Task3.run();
                case 4 -> Task4.run();
                case 5 -> Task5.run();
                case 6 -> Task6.run();
                case 0 -> System.out.println("Програма завершена.");
                default -> System.out.println("Помилка: недійсний пункт меню");
            }
        } while (choice != 0);
        scanner.close();
    }
}
