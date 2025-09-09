import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // start coding here
        String str = scanner.next();
        System.out.println(str.replaceAll("a", "b"));
        int condition1 = 175892;
        int condition2 = 98795;

        if ((condition1 & condition2) > 35925) {
            printXor(condition1 - condition2, condition1 | condition2); // 1
        } else {
            printXor(condition1 ^ condition2, condition1 & condition2); // 2
        }


        //fibonacci();
//        int greatestPrimeInRange = 2;
//        for (int number = 2; number <= 1000; number++) {
//            if (isPrime(number) && number > greatestPrimeInRange) {
//                System.out.println(greatestPrimeInRange +" - "+ number);
//                greatestPrimeInRange = number;
//            }
//        }


    }

    static void printXor(int condition1, int condition2) {
        System.out.println(condition1 ^ condition2);
    }

    static boolean isPrime(int number) {
        for (int i = 2; i <= number / 2; i++) {
            if (number % i != 0) {
                continue;
            } else {
                return false;
            }
        }
        return true;
    }

    static void fibonacci() {
        int prev = 0;
        int current = 1;
        for (int i = 0; i <= 25; i++) {
            int swap = prev;
            prev = current;
            current += swap;
            if (i ==19) {
                System.out.println(current);
            }
        }
    }
}

