public class FastPower {

    public static int fastPower(int x, int n) {
        if (n < 0) throw new IllegalArgumentException("n must be nonnegative.");
        if (n == 0) {
            return 1;
        }
        int half = fastPower(x, n / 2);
        int result = half * half;
        if (n % 2 != 0) {
            result = x * result;
        }
        return result;
    }

    public static void main(String[] args) {
        int x = 2;
        int n = 5;
        System.out.println(fastPower(x, n));
    }
}
