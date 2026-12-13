public class Fibonacci {

    public static int fibonacci(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be nonnegative.");
        if (n == 0 || n == 1) {
            return n;
        }
        int previous = fibonacci(n - 1);
        int beforePrevious = fibonacci(n - 2);
        int fib = previous + beforePrevious;
        return fib;
    }

    public static void main(String[] args) {
        System.out.println("Fibonacci number = " + fibonacci(10));
    }
}
