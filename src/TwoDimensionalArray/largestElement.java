package TwoDimensionalArray;
public class largestElement {
    public static void main(String[] args) {
        int[][] arr ={{23,43,45},{89,96,90},{35,78,67}};
        int m = arr.length;
        int n = arr[0].length;
        int largest = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(largest<arr[i][j]){
                    largest = arr[i][j];
                }
            }
        }
        System.out.println(largest);
    }
}
