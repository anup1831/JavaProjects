// You can experiment here, it won’t be checked

import java.util.Scanner;

public class Task {
  public static void main(String[] args) {
    // put your code here
    //Scanner scan = new Scanner(System.in);
    //int a = 10;
    //int b = 20;
    //int c = 30;
    boolean b1 = true; boolean b2 = false; boolean b3 = false;
    int result = (b1 && b2) ? 10 : (b2 || b3) ? 20 : 30;
//    int result = a > b ? (a > c ? a : c) : (b > c ? b : c);
    System.out.println(result);


  }
}
