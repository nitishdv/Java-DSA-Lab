import java.util.HashMap;

public class LongestZeroSumSubarray {

    public static int longestLength(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        // A zero sum at index j means the first j + 1 values sum to zero.
        map.put(0, -1);
        int len = 0;
        int sum = 0;
        for (int j = 0; j < arr.length; j++) {
            sum = sum + arr[j];
            // Repeated sums mean the elements between those indices add up to zero.
            if (map.containsKey(sum)) {
                len = Math.max(len, j - map.get(sum));
            } else {
                map.put(sum, j);
            }
        }
        return len;
    }

    public static void main(String[] args) {
        int[] arr = {15, -2, 2, -8, 1, 7, 10, 23};
        System.out.println("Longest zero-sum subarray length = " + longestLength(arr));
    }
}
