package basic_method_and_oops;

public class prgm7 {
    static class Encap {
        private int age;
        public void setAge(int age){
            this.age = age;
        }
        public int getAge(){
            return age;
        }
    }
    public static void main(String[] args){
        Encap obj = new Encap();
        obj.setAge(21);
        System.out.println(obj.getAge());
    }
}
