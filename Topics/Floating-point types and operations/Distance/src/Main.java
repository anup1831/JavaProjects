import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int miles = scanner.nextInt();
        int hour = scanner.nextInt();
        System.out.println((double) miles/hour);
    }
}