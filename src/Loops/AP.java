package Loops;

import java.util.Scanner;

public class AP {
    //arithmetic progression
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter n:");
        int n = sc.nextInt();
        // 4 7 10 13 16...
        for (int i=4; i<= (3*n)+1;i+=3)System.out.println(i);
    }
}
