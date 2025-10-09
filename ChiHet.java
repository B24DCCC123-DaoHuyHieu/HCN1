import java.util.Scanner;
import java.math.BigInteger;

public class ChiHet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        for (long i = 1; i <= x; i++) {

            BigInteger a = new BigInteger(sc.next());
            BigInteger b = new BigInteger(sc.next());
            if ((a.mod(b)).equals(BigInteger.ZERO) || (b.mod(a)).equals(BigInteger.ZERO))
                System.out.println("YES");
            else
                System.out.println("NO");
        }
        sc.close();
    }

}
