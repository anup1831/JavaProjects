import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        // read the integer from the input
        int inputInteger = inputScanner.nextInt();

        // your code here - increase the integer by 1, then decrease it by 2, and finally increase it by 3
        inputInteger++;
        inputInteger -= 2;
        inputInteger += 3;
        // print the final computed integer
        System.out.println(inputInteger);

        int a = 4; // =4
        int b = a++; //=4, a = 5
        int c = --a + b++; // c = 8, a = 4, b = 5
        int result = ++a - (c++ - b) + c; //  result = 4 - (8 - 5) + 9
        System.out.println(result);

        //int n = 10;
        //n--;
        //System.out.println(n++);

        int n = 0;
        System.out.print(++n);
        System.out.print(n++);
        System.out.print(n++);
    }
}