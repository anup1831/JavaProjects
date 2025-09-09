import java.sql.Array;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        int[] numArray = new int[number];
        int sum = 0;

        for (int i = 0; i < numArray.length; i++) {
            numArray[i] = scanner.nextInt();;
        }

        for (int i = 0; i <numArray.length; i++){
            if (numArray[i] % 6 == 0) {
                sum+=numArray[i];
            }
        }

        System.out.println(sum);
    }
}