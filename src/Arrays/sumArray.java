package Arrays;
public class sumArray {
    public static void main(String[] args) {
        int [] arr = {12,34,56,78,96,35,35};
        int sum = 0;
        for(int i=0;i< arr.length;i++){
            sum = sum + arr[i];
            //System.out.print(sum+" ");
        }
        System.out.println(sum);
    }
}
