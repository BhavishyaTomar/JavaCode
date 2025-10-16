package Conditional;

import java.util.Scanner;

public class logicalOperator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n%5 ==0 || n%3 == 0) System.out.println("number is divisible");
        else System.out.println("number is not divisible");
    }
}
