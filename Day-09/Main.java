
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            int ans = 0;
            char current = 'R';

            for (int i = 0; i < n; i++) {

                if (s.charAt(i) != current) {
                    ans++;
                    current = s.charAt(i);
                }

                // Automatic color switch
                current = (current == 'R') ? 'B' : 'R';
            }

            System.out.println(ans);
        }

        sc.close();
    }
}
