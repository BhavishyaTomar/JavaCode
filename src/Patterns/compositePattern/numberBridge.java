package Patterns.compositePattern;
import java.util.Scanner;
public class numberBridge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number:");
        int n= sc.nextInt();
        for(int i=1;i<=2*n-1;i++){
            System.out.print(i+" ");
        }
        n--;
        System.out.println();
        for(int i=1; i<=n;i++) {
            int a=1;
            for (int j = 1; j <= n+1- i; j++) {
                System.out.print(a++ + " ");
            }
            for (int j = 1; j <= 2*i-1; j++) {
                System.out.print(" " + " ");
                a++;
            }
            for( int j =5;j<=n+5-i;j++){
                System.out.print(a++ +" ");
            }
            System.out.println();
        }
    }
}
