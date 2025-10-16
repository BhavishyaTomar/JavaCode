package Methods;
import java.util.Scanner;
public class combination {
    public static int fact(int x){
        int xfact =1;
        for (int i = 1; i <= x; i++) {
            xfact *= i;
        }
        return xfact;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r= sc.nextInt();

        int nFact = fact(n);
        int rFact = fact(r);
        int n_rFact = fact(n-r);

        int ncr = nFact/(rFact*n_rFact);
        System.out.println(ncr);
    }
}
