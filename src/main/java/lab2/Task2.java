package lab2;
import java.util.Scanner;


public class Task2 {
    public static void run() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть a: ");
        while (!scanner.hasNextInt()) {
            System.out.println("\n" + "Помилка: введіть дійсне число");
            scanner.next();
        }
        int a = scanner.nextInt();
        System.out.print("Введіть b: ");
        while (!scanner.hasNextInt()) {
            System.out.println("\n" + "Помилка: введіть дійсне число");
            scanner.next();
        }
        int b = scanner.nextInt();



        if( a > b){
            System.out.println(a + " більше " + b);
            } else {
                System.out.println(a + " менше " + b);

            }
        }
    }

