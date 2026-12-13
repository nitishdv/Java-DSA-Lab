import java.util.ArrayList;

public class NumberProblems {
    public static long reverseNumber(int n) {
        long result = 0;
        while (n != 0) {
            result = result * 10 + n % 10;
            n /= 10;
        }
        return result;
    }

    public static String integerToBinary(int n) {
        if (n < 0) throw new IllegalArgumentException("Enter a nonnegative number.");
        if (n == 0) return "0";
        String binary = "";
        while (n > 0) {
            binary = n % 2 + binary;
            n /= 2;
        }
        return binary;
    }

    public static int binaryToInteger(String binary) {
        int result = 0;
        for (char digit : binary.toCharArray()) {
            if (digit != '0' && digit != '1')
                throw new IllegalArgumentException("Use only 0 or 1.");
            result = result * 2 + (digit - '0');
        }
        return result;
    }

    public static double power(int x, int n) {
        double result = 1;
        double base = x;
        long exponent = Math.abs((long) n);
        // Squaring the base halves the number of powers still to multiply.
        while (exponent > 0) {
            if (exponent % 2 == 1) result *= base;
            base *= base;
            exponent /= 2;
        }
        return n < 0 ? 1 / result : result;
    }

    public static int countDigits(int n) {
        int count = 0;
        do {
            count++;
            n /= 10;
        } while (n != 0);
        return count;
    }

    public static boolean isArmstrongNumber(int n) {
        if (n < 0) return false;
        int original = n;
        int digits = countDigits(n);
        long sum = 0;
        while (n > 0) {
            sum += (long) Math.pow(n % 10, digits);
            n /= 10;
        }
        return sum == original;
    }

    public static boolean isPalindromeNumber(int n) {
        return n >= 0 && reverseNumber(n) == n;
    }

    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static ArrayList<Integer> divisors(int n) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) list.add(i);
        }
        return list;
    }

    public static long gcdByTrial(int a, int b) {
        long x = Math.abs((long) a);
        long y = Math.abs((long) b);
        if (x == 0 || y == 0) return Math.max(x, y);
        long answer = 1;
        for (long i = 1; i <= Math.min(x, y); i++) {
            if (x % i == 0 && y % i == 0) answer = i;
        }
        return answer;
    }

    // Euclid's algorithm keeps the same GCD when we replace a number with the remainder.
    public static long gcd(int a, int b) {
        long x = Math.abs((long) a);
        long y = Math.abs((long) b);
        while (y != 0) {
            long remainder = x % y;
            x = y;
            y = remainder;
        }
        return x;
    }

    public static long lcm(int a, int b) {
        if (a == 0 || b == 0) return 0;
        return Math.abs((long) a * b) / gcd(a, b);
    }

    public static boolean isPerfectNumber(int n) {
        if (n <= 1) return false;
        long sum = 0;
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) sum += i;
        }
        return sum == n;
    }

    public static boolean isEven(int n) {
        return (n & 1) == 0;
    }

    public static void printPrimes(int n) {
        if (n < 2) return;
        // Sieve of Eratosthenes. Each prime marks its multiples as composite.
        boolean[] composite = new boolean[n + 1];
        for (int i = 2; i <= n / i; i++) {
            if (!composite[i]) {
                for (int j = i * i; j <= n; j += i) composite[j] = true;
            }
        }
        int count = 0;
        for (int i = 2; i <= n; i++) {
            if (!composite[i]) {
                System.out.print(i + " ");
                count++;
            }
        }
        System.out.println();
        System.out.println("Total primes = " + count);
    }

    public static void main(String[] args) {
        System.out.println("1234 reversed = " + reverseNumber(1234));
        System.out.println("7 in binary = " + integerToBinary(7));
        System.out.println("111 in decimal = " + binaryToInteger("111"));
        System.out.println("2 to the power of 5 = " + power(2, 5));
        System.out.println("Digits in 970090 = " + countDigits(970090));
        System.out.println("153 is an Armstrong number = " + isArmstrongNumber(153));
        System.out.println("1221 is a palindrome = " + isPalindromeNumber(1221));
        System.out.println("17 is prime = " + isPrime(17));
        System.out.println("Divisors of 225 = " + divisors(225));
        System.out.println("GCD of 24 and 36 by trial = " + gcdByTrial(24, 36));
        System.out.println("GCD of 24 and 36 by Euclid's algorithm = " + gcd(24, 36));
        System.out.println("LCM of 24 and 36 = " + lcm(24, 36));
        System.out.println("28 is a perfect number = " + isPerfectNumber(28));
        System.out.println("12 is even = " + isEven(12));
        System.out.println("Primes up to 20");
        printPrimes(20);
    }
}
