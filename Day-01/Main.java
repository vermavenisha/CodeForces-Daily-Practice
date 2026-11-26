
import java.util.*;

public class Main {

    static ArrayList<Integer>[] rds;
    static int[] parent, sub, order;
    static int n;

    // Check whether a path can cover all edges
    // whose subtree size is greater than k.
    static boolean check(int k) {

        boolean[] marked = new boolean[n];

        // Mark both endpoints of every important edge.
        for (int v = 1; v < n; v++) {
            if (sub[v] > k) {
                marked[v] = true;
                marked[parent[v]] = true;
            }
        }

        // Calculate number of marked vertices
        // in every subtree.
        int[] cnt = new int[n];

        int total = 0;

        for (int v = 0; v < n; v++) {
            if (marked[v]) {
                cnt[v] = 1;
                total++;
            }
        }

        // Bottom-up subtree calculation.
        for (int i = n - 1; i > 0; i--) {
            int v = order[i];
            cnt[parent[v]] += cnt[v];
        }

        // Check whether any vertex has
        // more than two marked directions.
        for (int v = 0; v < n; v++) {

            int directions = 0;

            // Parent-side direction.
            if (parent[v] != -1 &&
                total - cnt[v] > 0) {
                directions++;
            }

            // Child-side directions.
            for (int u : rds[v]) {

                if (parent[u] == v && cnt[u] > 0) {
                    directions++;
                }
            }

            if (directions > 2) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            n = sc.nextInt();

            // Build adjacency lists.
            rds = new ArrayList[n];

            for (int i = 0; i < n; i++) {
                rds[i] = new ArrayList<>();
            }

            for (int i = 0; i < n - 1; i++) {

                int u = sc.nextInt() - 1;
                int v = sc.nextInt() - 1;

                rds[u].add(v);
                rds[v].add(u);
            }

            parent = new int[n];
            sub = new int[n];
            order = new int[n];

            Arrays.fill(parent, -1);

            // Iterative DFS.
            int[] stack = new int[n];

            int top = 0;
            int idx = 0;

            stack[top++] = 0;
            parent[0] = -1;

            while (top > 0) {

                int v = stack[--top];

                order[idx++] = v;

                for (int u : rds[v]) {

                    if (u == parent[v]) {
                        continue;
                    }

                    parent[u] = v;
                    stack[top++] = u;
                }
            }

            // Calculate subtree sizes.
            Arrays.fill(sub, 1);

            for (int i = n - 1; i > 0; i--) {

                int v = order[i];

                sub[parent[v]] += sub[v];
            }

            // Binary search for minimum K.
            int low = 0;
            int high = n;

            while (low < high) {

                int mid = low + (high - low) / 2;

                if (check(mid)) {
                    high = mid;
                } else {
                    low = mid + 1;
                }
            }

            int k = low;

            int rch = n - k;

            System.out.println(rch);
        }

        sc.close();
    }
}
