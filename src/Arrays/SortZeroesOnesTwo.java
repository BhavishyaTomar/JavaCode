package Arrays;
public class SortZeroesOnesTwo {
    public static void swap(int[] arr, int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j]=temp;

    }
    public static void main(String[] args) {
        int [] arr ={0,1,2,1,1,0,2,1,0,2,2,0,1,2};
        int l =0;
        int m = 0;
        int h=arr.length-1;
        while(m<=h){
            if(arr[m]==0){
                swap(arr,l,m);
                l++;
                m++;
            }
            if(arr[m]==1){
                m++;
            }
            if(arr[m]==2){
                swap(arr,m,h);
                h--;
            }
        }
        for(int ele: arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
}
