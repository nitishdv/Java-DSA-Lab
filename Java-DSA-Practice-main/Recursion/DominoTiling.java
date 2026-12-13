public class DominoTiling {
    // Cover a 2 by n floor by placing one vertical domino or two horizontal ones.
    public static int tiling(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be nonnegative.");
        if (n == 0 || n == 1) {
            return 1;
        }
        int vertical = tiling(n - 1);
        int horizontal = tiling(n - 2);
        return vertical + horizontal;
    }

    public static void main(String[] args) {
        System.out.println("Number of ways = " + tiling(3));
    }
}
