import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a :");
        double a = scanner.nextInt();
        System.out.print("Enter b :");
        double b = scanner.nextInt();
        double c = Math.sqrt(a * a + b * b);
        System.out.println("c = " + c);
        scanner.close();

    }
}
