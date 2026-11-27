
import java.io.*;
import java.util.*;

public class Main {

    static final int INF = (int) 1e9;

    static class FastScanner {
        BufferedReader br;
        StringTokenizer st;

        FastScanner() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() throws IOException {
            while (st == null || !st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            return st.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }
    }

    static class Event implements Comparable<Event> {
        int moment, type, idx;

        Event(int moment, int type, int idx) {
            this.moment = moment;
            this.type = type;
            this.idx = idx;
        }

        public int compareTo(Event other) {
            if (moment != other.moment)
                return Integer.compare(moment, other.moment);

            if (type != other.type)
                return Integer.compare(type, other.type);

            return Integer.compare(idx, other.idx);
        }
    }

    static class Fenwick {
        int n;
        int[] bit;

        Fenwick(int n) {
            this.n = n;
            bit = new int[n + 1];
        }

        void add(int i, int val) {
            i++;

            while (i <= n) {
                bit[i] += val;
                i += i & -i;
            }
        }

        int sum(int i) {
            int res = 0;
            i++;

            while (i > 0) {
                res += bit[i];
                i -= i & -i;
            }

            return res;
        }

        int query(int l, int r) {
            if (l > r) return 0;
            return sum(r) - sum(l - 1);
        }
    }

    static void solve(FastScanner fs) throws IOException {

        int n = fs.nextInt();

        int[] l = new int[n];
        int[] r = new int[n];

        // IMPORTANT: Convert only l to 0-based indexing.
        for (int i = 1; i < n; i++) {
            l[i] = fs.nextInt() - 1;
            r[i] = fs.nextInt();
        }

        // Calculate h[]
        int[] h = new int[n];
        Arrays.fill(h, INF);

        TreeSet<Integer> set = new TreeSet<>();

        for (int i = 0; i < n; i++) {
            set.add(i);
        }

        for (int i = 1; i < n; i++) {

            while (true) {

                Integer j = set.ceiling(l[i]);

                if (j == null || j >= r[i]) {
                    break;
                }

                h[j] = i;
                set.remove(j);
            }
        }

        // Create events
        ArrayList<Event> events = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            events.add(new Event(h[i], 0, i));
        }

        for (int i = 1; i < n; i++) {
            events.add(new Event(r[i] - 1, 1, i));
        }

        // Initialize Fenwick Tree
        Fenwick fw = new Fenwick(n);

        for (int i = 0; i < n; i++) {
            fw.add(i, 1);
        }

        // Sort events
        Collections.sort(events);

        long ans = 0;

        // Process events
        for (Event e : events) {

            if (e.type == 0) {

                fw.add(e.idx, -1);

            } else {

                ans += fw.query(
                    l[e.idx],
                    r[e.idx] - 1
                );
            }
        }

        System.out.println(ans);
    }

    public static void main(String[] args) throws IOException {

        FastScanner fs = new FastScanner();

        int t = fs.nextInt();

        while (t-- > 0) {
            solve(fs);
        }
    }
}

