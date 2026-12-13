public class SumOfNaturalNumbers {

    public static int sumOfNumbers(int n) {
        if (n <= 0) {
            return 0;
        }
        int f = sumOfNumbers(n - 1);
        int fn = n + f;
        return fn;
    }

    public static void main(String[] args) {
        System.out.println("Sum of the first n numbers = " + sumOfNumbers(5));
    }
}
