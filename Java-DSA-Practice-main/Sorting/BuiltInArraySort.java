import java.util.Arrays;

public class BuiltInArraySort {

    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {14, 2, 5, 68, 54, 1};
        Arrays.sort(arr);
        printArray(arr);
    }
}
