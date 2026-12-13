public class Power {

    public static int power(int x, int n) {
        if (n < 0) throw new IllegalArgumentException("n must be nonnegative.");
        if (n == 0) {
            return 1;
        }
        int xnm1 = power(x, n - 1);
        return x * xnm1;
    }

    public static void main(String[] args) {
        System.out.println(power(2, 10));
    }
}
