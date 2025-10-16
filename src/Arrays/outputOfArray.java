package Arrays;
import java.util.Scanner;
public class outputOfArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[6];
        // input--> loops
        for (int i = 0; i <=5 ; i++) {
            arr[i]=sc.nextInt();
        }
        // output --> loops
        for( int i=0;i<=5;i++){
            System.out.print(arr[i]+" ");
        }

    }
}
