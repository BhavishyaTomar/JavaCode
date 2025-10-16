package Arrays;

public class initialiseArray {
    public static void main(String[] args) {
        int [] arr = {10,20,39,46,56,7,4,3,25,3};
        int n = arr.length;
        System.out.println("number of elements in array:" + n);
        for (int i = 0; i <n-1 ; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
