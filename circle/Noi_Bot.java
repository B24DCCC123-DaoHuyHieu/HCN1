import java.util.Scanner;

public class Noi_Bot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int[] a = new int[N];
        for (int i = 0; i < N; i++) {
            a[i] = sc.nextInt();
        }

        int step = 1; // đếm bước
        for (int i = 0; i < N - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < N - i - 1; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                    swapped = true;
                }
            }

            if (swapped) {
                System.out.print("Buoc " + step + ": ");
                for (int k = 0; k < N; k++) {
                    System.out.print(a[k] + (k < N - 1 ? " " : ""));
                }
                System.out.println();
                step++;
            }
        }

        sc.close();
    }
}
