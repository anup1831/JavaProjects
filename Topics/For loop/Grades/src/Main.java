import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        String[] grades = new String[n];
        int countA = 0; int countB = 0; int countC = 0; int countD = 0;

        for (int i = 0; i < n; i++) {
            scanner.next();
            switch (scanner.next()){
                case "A" : countA +=1;
                break;
                case "B": countB++;
                break;
                case "C": countC++;
                break;
                case "D": countD++;
                break;
            }
        }

//        for (int i = 0; i < grades.length; i++) {
//            if (grades[i].equalsIgnoreCase("A")){
//                countA += 1;
//            } else if (grades[i].equalsIgnoreCase("B")) {
//                countB += 1;
//            } else if (grades[i].equalsIgnoreCase("C")) {
//                countC += 1;
//            } else {
//                countD += 1;
//            }
//        }

        System.out.println(countD+ " "+countC+ " "+countB+ " "+countA);


    }
}