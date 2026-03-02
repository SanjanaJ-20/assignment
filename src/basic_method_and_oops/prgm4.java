package basic_method_and_oops;

public class prgm4 {
    static class Calculator {
        static int add(int a,int b){
            return a+b;
        }
        static int subtract(int a,int b){
            return a-b;
        }

    }
    public static void main(String[] args){
        System.out.println(Calculator.add(2,3));
        System.out.println(Calculator.subtract(5,3));
    }
}
