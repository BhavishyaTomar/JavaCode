package Methods;
public class swapOFTwoNumber {
    public static void fun(int a, int b){
        int temp =  a;
        a =  b;
        b= temp;
        System.out.println(a+" "+b);
    }
    public static void main(String[] args) {
        int a= 5;
        int b=10;
        System.out.println(a + " "+ b);
        fun(a,b);
        //System.out.println(a +" "+ b);
    }
}
