import java.math.BigInteger;
import java.util.Scanner;

public class Nguyen_To {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        for (long i = 1; i <= x; i++) {
            BigInteger a = new BigInteger(sc.next());
            if (a.isProbablePrime(10)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
        sc.close();
    }
}
