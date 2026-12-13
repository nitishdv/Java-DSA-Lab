import java.util.function.IntConsumer;

public class IterativeBinarySearch {
    // The array must be sorted in ascending order.
    public static int binarySearch(int[] num, int key) {
        return binarySearch(num, key, ignored -> {});
    }

    // Report each inspected index so callers can trace the search.
    public static int binarySearch(int[] num, int key, IntConsumer visit) {
        int start = 0, end = num.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            visit.accept(mid);
            if (num[mid] == key) {
                return mid;
            }
            if (num[mid] < key) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] num = {2, 5, 6, 7, 12, 66};
        int key = 5;
        int index = binarySearch(num, key);
        if (index == -1) {
            System.out.println("Key not found");
        } else {
            System.out.println("Found at index " + index);
        }
    }
}
