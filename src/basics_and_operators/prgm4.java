package basics_and_operators;

import java.util.Scanner;

public class prgm4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the temperature in celsius ");
        int c = sc.nextInt();
        double f = (double)((c*1.8) +32);
        System.out.println("the temperature in farenheit is "+ f);
    }
}
