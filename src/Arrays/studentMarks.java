package Arrays;
public class studentMarks {
    public static void main(String[] args) {
        int[] marks = {70,60,50,40,30,67,54,33,20,70};
        int n = marks.length;
        for (int i = 0; i < n-1; i++) {
            if ( marks[i] < 35){
                System.out.print(i+" ");
            }
        }
    }
}
