public class IntegerSquareRoot {

    public static int floorSqrt(int x) {
        if (x < 0) throw new IllegalArgumentException("Enter a nonnegative number.");
        int start = 0;
        int end = x;
        int ans = 0;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            long val = (long) mid * mid;
            if (val == x) {
                return mid;
            } else if (val < x) {
                ans = mid;
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int x = 25;
        System.out.println("Integer square root of " + x + " is " + floorSqrt(x));
    }
}
