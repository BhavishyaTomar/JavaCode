package Arrays;
import java.util.Scanner;
public class twoSum {
    public static void main(String[] args) {
        int [] arr = {2,4,5,6,7,3,8};
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the target sum of the number:");
        int n = sc.nextInt();
        for (int i = 0 ; i<arr.length;i++){
            for (int j = i+1; j < arr.length ; j++) {
                if (arr[i] + arr[j] == n) {
                    System.out.println(arr[i] +" "+ arr[j]);
                }
            }
        }
    }
}
