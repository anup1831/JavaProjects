import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int input = scanner.nextInt();

        int remainder = input % 2;
        int product = input % 2 * 3;
        System.out.println(remainder);
        System.out.println(product);

        scanner.close();
    }
}