package basics_and_operators;

import java.util.Scanner;

public class prgm5a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of a ");
        int a = sc.nextInt();
        System.out.println("enter the value of b ");
        int b = sc.nextInt();
        //without third variable
         a=a+b;
         b=a-b;
         a=a-b;
        System.out.println("after swapping");
        System.out.println("a="+a);
        System.out.println("b="+b);

    }
}
