
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            long[] b = new long[n];

            for (int i = 0; i < n; i++) {
                long x = sc.nextLong();

                if (i % 2 == 0) {
                    b[i] = -x;
                } else {
                    b[i] = x;
                }
            }

            Arrays.sort(b);

            long ans = 0;

            for (int i = 0; i < n; i++) {
                if (i < (n + 1) / 2) {
                    ans -= b[i];
                } else {
                    ans += b[i];
                }
            }

            System.out.println(ans);
        }

        sc.close();
    }
}
