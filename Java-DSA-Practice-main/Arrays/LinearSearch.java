import java.util.function.IntConsumer;

public class LinearSearch {

    public static int linearSearch(int[] arr, int size, int elem) {
        return linearSearch(arr, size, elem, ignored -> {});
    }

    // Report each inspected index so callers can trace the search.
    public static int linearSearch(int[] arr, int size, int elem, IntConsumer visit) {
        for (int i = 0; i < size; i++) {
            visit.accept(i);
            if (arr[i] == elem) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 5, 1};
        int size = arr.length;
        int elem = 1;
        int index = linearSearch(arr, size, elem);
        if (index == -1) {
            System.out.println("Element not found!");
        } else {
            System.out.println("Element found at index " + index);
        }
    }
}
