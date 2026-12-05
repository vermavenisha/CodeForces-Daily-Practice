
import java.io.*;
import java.util.*;

public class Main {

    static final long MOD = 676767677L;

    static long[] fact;
    static long[] invFact;

    static int[] left;
    static int[] right;
    static int[] depth;

    // Fast modular exponentiation
    static long power(long a, long b) {

        long result = 1;

        while (b > 0) {

            if ((b & 1) == 1) {
                result = result * a % MOD;
            }

            a = a * a % MOD;
            b >>= 1;
        }

        return result;
    }

    // Precompute factorials and inverse factorials
    static void precompute(int maxN) {

        fact = new long[maxN + 1];
        invFact = new long[maxN + 1];

        fact[0] = 1;

        for (int i = 1; i <= maxN; i++) {
            fact[i] = fact[i - 1] * i % MOD;
        }

        invFact[maxN] = power(fact[maxN], MOD - 2);

        for (int i = maxN; i >= 1; i--) {
            invFact[i - 1] = invFact[i] * i % MOD;
        }
    }

    // Calculate nCr modulo MOD
    static long nCr(int n, int r) {

        if (r < 0 || r > n) {
            return 0;
        }

        return fact[n] * invFact[r] % MOD
                * invFact[n - r] % MOD;
    }

    // Construct binary search tree information
    static void buildTree(int l, int r,
                          int low, int high, int d) {

        if (l > r) {
            return;
        }

        int mid = (l + r) / 2;

        left[mid] = low;
        right[mid] = high;
        depth[mid] = d;

        // Left subtree
        buildTree(l, mid - 1, low, mid, d + 1);

        // Right subtree
        buildTree(mid + 1, r, mid, high, d + 1);
    }

    static long solve(int n, int m) {

        left = new int[n + 1];
        right = new int[n + 1];
        depth = new int[n + 1];

        // Build the binary search tree
        // 0 and n+1 indicate missing ancestors
        buildTree(1, n, 0, n + 1, 1);

        // Total number of non-decreasing arrays
        long total = nCr(n + m - 1, n);

        long ans = 0;

        for (int i = 1; i <= n; i++) {

            int L = left[i];
            int R = right[i];

            long count = total;

            // Left ancestor exists
            if (L != 0) {

                int x = i - L;

                long subtractLeft =
                        nCr(m + n - x - 1, n - x);

                count = (count - subtractLeft + MOD) % MOD;
            }

            // Right ancestor exists
            if (R != n + 1) {

                int y = R - i;

                long subtractRight =
                        nCr(m + n - y - 1, n - y);

                count = (count - subtractRight + MOD) % MOD;
            }

            // Both ancestors exist:
            // Add back arrays counted in both subtractions
            if (L != 0 && R != n + 1) {

                int x = i - L;
                int y = R - i;

                long addBack =
                        nCr(m + n - x - y - 1,
                            n - x - y);

                count = (count + addBack) % MOD;
            }

            // Contribution = depth * valid arrays
            ans = (ans + count * depth[i]) % MOD;
        }

        return ans;
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        int t = Integer.parseInt(br.readLine().trim());

        int[][] tests = new int[t][2];

        int maxN = 0;

        for (int i = 0; i < t; i++) {

            StringTokenizer st =
                    new StringTokenizer(br.readLine());

            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            tests[i][0] = n;
            tests[i][1] = m;

            maxN = Math.max(maxN, n + m - 1);
        }

        // Precompute only once for all test cases
        precompute(maxN);

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < t; i++) {

            int n = tests[i][0];
            int m = tests[i][1];

            sb.append(solve(n, m)).append('\n');
        }

        System.out.print(sb);
    }
}
