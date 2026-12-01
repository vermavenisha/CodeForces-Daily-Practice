
import java.io.*;
import java.util.*;

public class Main {

    static final long MOD = 998244353L;

    static long[] calculate(int start, int steps, int limit) {

        long[] dp = new long[limit + 1];
        long[] ndp = new long[limit + 1];
        long[] pref = new long[limit + 1];

        dp[start] = 1;

        for (int step = 1; step <= steps; step++) {

            // Build prefix sums
            pref[0] = 0;

            for (int x = 1; x <= limit; x++) {
                pref[x] = (pref[x - 1] + dp[x]) % MOD;
            }

            // Calculate next DP
            for (int y = 1; y <= limit; y++) {

                int left = y;
                int right = Math.min(limit, 2 * y - 1);

                ndp[y] = (pref[right] - pref[left - 1] + MOD) % MOD;
            }

            // Swap arrays
            long[] temp = dp;
            dp = ndp;
            ndp = temp;

            Arrays.fill(ndp, 0);
        }

        return dp;
    }

    static long solve(int n, int m) {

        int limit = m + 2;
        long ans = 0;

        // Case 1: Start = m+1, End = 1
        long[] dp1 = calculate(m + 1, n - 1, limit);

        ans = (ans + dp1[1]) % MOD;

        // Case 2 and Case 3: Start = m+2
        long[] dp2 = new long[limit + 1];
        dp2[m + 2] = 1;

        long[] ndp = new long[limit + 1];
        long[] pref = new long[limit + 1];

        for (int step = 0; step <= n - 2; step++) {

            // Case 3: Reach value 2, then take 2 -> 1
            ans = (ans + dp2[2]) % MOD;

            // Build prefix sums
            pref[0] = 0;

            for (int x = 1; x <= limit; x++) {
                pref[x] = (pref[x - 1] + dp2[x]) % MOD;
            }

            // Calculate next DP
            for (int y = 1; y <= limit; y++) {

                int right = Math.min(limit, 2 * y - 1);

                ndp[y] = (pref[right] - pref[y - 1] + MOD) % MOD;
            }

            long[] temp = dp2;
            dp2 = ndp;
            ndp = temp;

            Arrays.fill(ndp, 0);
        }

        // Case 2: Exactly n-1 transitions, ending at 2
        ans = (ans + dp2[2]) % MOD;

        return ans;
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        StringBuilder sb = new StringBuilder();

        int t = Integer.parseInt(br.readLine().trim());

        while (t-- > 0) {

            StringTokenizer st = new StringTokenizer(br.readLine());

            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            sb.append(solve(n, m)).append('\n');
        }

        System.out.print(sb);
    }
}
