package Arrays;
import java.util.Arrays;
public class copyOfArray {
    public static void main(String[] args) {
        int [] arr = {14,65,4,765,36,86,34};
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
//        int [] n = arr;
//        n[0] = 50;
//        for (int i = 0; i < n.length; i++) {
//            System.out.print(n[i]+" ");
//        }
        int [] brr = Arrays.copyOf(arr,arr.length);
        brr[0] = 50;
        for (int i = 0; i < brr.length; i++) {
            System.out.print(brr[i]+" ");
        }
        System.out.println();
        System.out.print(arr[0]);
    }
}
