package Searching;
import java.util.Scanner;
public class linearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the target element:");
        int x = sc.nextInt();
        System.out.print("Enter the size of array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the array element:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        boolean flag = false; // false means element not found
        for (int i = 0; i < n; i++) {
            if(arr[i] == x) {
                flag = true;
                break;
            }
        }
        if(flag == true) System.out.print(" element found");
        else System.out.print(" element not found");
    }
}
