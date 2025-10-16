package Arrays;

import java.util.Arrays;

public class builtInMethods {
    public static void main(String[] args) {
        int [] arr = {14,65,4,765,36,86,34};
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        Arrays.sort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
