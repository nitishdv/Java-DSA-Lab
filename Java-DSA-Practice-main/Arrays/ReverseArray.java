public class ReverseArray {

    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void reverseArray(int[] arr) {
        int start = 0, end = arr.length - 1;
        while (start < end) {
            int temp = arr[end];
            arr[end] = arr[start];
            arr[start] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {44, 12, 88, 56, 1};
        System.out.println("Original array");
        printArray(arr);
        reverseArray(arr);
        System.out.println("Reversed array");
        printArray(arr);
    }
}
