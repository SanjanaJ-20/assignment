package condition_and_loops;

import java.util.Scanner;

public class prgm1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number to check: ");
        int a = sc.nextInt();
        if (a%2==0){
            System.out.println("the number is even");
        }
        else{
            System.out.println("the number is odd");
        }
    }
}
