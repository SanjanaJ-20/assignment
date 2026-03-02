package basic_method_and_oops;

public class prgm3 {
    static class Student {
        String name;
        int marks;

        static void display(String name, int marks) {
            System.out.println("Name: " + name);
            System.out.println("Marks: " + marks);
        }
    }
    public static void main(String[] args) {
        Student.display("abc",90);
        Student.display("def",95);
    }
}
