package basics_and_operators;

import java.util.Scanner;

public class prgm2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of a: ");
        int a = sc.nextInt();
        System.out.println("enter the value of b: ");
        int b = sc.nextInt();

        System.out.println("added value is "+ (a+b));
        System.out.println("subtracted value is "+ (a-b));
        System.out.println("multiplied value is "+ (a*b));
        double r = (double)a/b;
        System.out.println("divided value is "+ r);
    }
}
