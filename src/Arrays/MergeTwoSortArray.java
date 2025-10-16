package Arrays;
public class MergeTwoSortArray {
    public static void main(String[] args) {
        int [] a ={1,3,5,7};
        int [] b ={2,4,6,8};
        int [] c =new int[a.length+b.length];
        int i=0 ,j=0 ,k=0;
        int n = a.length , m = b.length;
        while(i<n && j<m){
            if(a[i]<=b[j]) {
                c[k]=a[i];
                i++;
                k++;
            }
            else {
                c[k]=b[j];
                j++;
                k++;
            };
        }
        while (i < n) {
            c[k++] = a[i++];
        }
        while (j < m) {
            c[k++] = b[j++];
        }
        for(int ele: c ){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
}
