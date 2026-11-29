
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            // Read the three variables
            long u = sc.nextLong();
            long a = sc.nextLong();
            long b = sc.nextLong();

            long blocks = b + 1;

            long low = 0;
            long high = 30 * blocks;

            while (high - low > 1) {

                long rounds = (low + high) / 2;

                long q = rounds / blocks;
                long rem = rounds % blocks;

                long distance =
                    (blocks + rem) * (1L << q) - blocks;

                long sunnyPosition = u + a * rounds;

                if (distance < sunnyPosition) {
                    low = rounds;
                } else {
                    high = rounds;
                }
            }

            System.out.println(u + a * low);
        }

        sc.close();
    }
}
