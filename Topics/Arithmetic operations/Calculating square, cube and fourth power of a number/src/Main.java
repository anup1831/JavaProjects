import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Create a Scanner object to read input
        Scanner in = new Scanner(System.in);
        // Read the next integer
        int n = in.nextInt();
        System.out.println(n * n);
        System.out.println(n * n * n);
        System.out.println(n * n * n * n);
        double originalPrice = 100.0;
        double discountPercentage = 20.0;
        double discountAmount = originalPrice * (discountPercentage / 100);
        double finalPrice = originalPrice - discountAmount;
        System.out.println("Final price - "+finalPrice);
        int a = 5 + 7;
        int b = a * 3;
        int c = b / 4;
        int d = b % c;
        System.out.println(d);
        System.out.println(2 + (-3) + 5 + (-8));
    }
}