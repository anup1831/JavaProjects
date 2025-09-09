import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // put your code here
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int step1 = n + 1;
        int step2 = step1 * n;
        int step3 = step2 + 2;
        int step4 = step3 * n;
        int result = step4 + 3;
        System.out.println(result);
    }
}