package Arrays;
public class reverseArray {
    public static void main(String[] args) {
        int [] arr = {10,20,30,40,50,60};
        for( int ele : arr){
            System.out.print( ele+" ");
        }
        for(int i =0 ; i<arr.length/2;i++){
            int j = arr.length-1-i;
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
        System.out.println();
        for( int ele : arr){
            System.out.print( ele+" ");
        }
    }
}
