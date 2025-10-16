package Methods;
public class moreAboutMethods {
    public static void fun1(){
        for (int i = 0; i < 10; i++) {
            System.out.print( i+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        System.out.println("yo yo");
        fun1();
        fun2();
        System.out.println("Gian");
        fun3();
    }
    public static void fun2(){
        System.out.println("hi, good morning");
    }
    public static void fun3(){
        System.out.println("how are u");
    }
}
