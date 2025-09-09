import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int startVal = scanner.nextInt();
        int endVal = scanner.nextInt();
        int sum = 0;

        for (int i = startVal; i <= endVal; i++) {
            sum += i;
        }

        System.out.println(sum);

    }
}