public class Factorial {

    public static int factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be nonnegative.");
        if (n == 0) {
            return 1;
        }
        int f = factorial(n - 1);
        int fn = n * f;
        return fn;
    }

    public static void main(String[] args) {
        System.out.println("Factorial = " + factorial(5));
    }
}
