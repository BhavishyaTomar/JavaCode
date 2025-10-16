package Conditional;

import java.util.Scanner;

public class profitLoss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the cost price:");
        int cp = sc.nextInt();
        System.out.print("enter the selling price:");
        int sp = sc.nextInt();
        if (cp<sp) {
            System.out.println("profit");
            System.out.println("how much profit:"+(sp-cp));
        }
        else if (cp == sp) {
            System.out.println("no profit no loss");
        }
        else {
            System.out.println("loss");
            System.out.println("how much loss:"+(cp-sp));
        }
    }
}
