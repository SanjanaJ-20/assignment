package condition_and_loops;

import java.util.Scanner;

public class prgm3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the year to be checked: ");
        int a = sc.nextInt();
        if(a%400==0 ){
            System.out.println("leap year");
        }
        else if(a%4==0 && a%100!=0) {
            System.out.println("leap year");
        }
        else {
            System.out.println("not a leap year");
        }

    }
}
