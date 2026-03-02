package basics_and_operators;

import java.util.Scanner;

public class prgm3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of radius ");
        int r = sc.nextInt();
        float pi=3.14f;
        float a = pi*r*r;
        System.out.println("the are of the circle is "+a);
    }
}
