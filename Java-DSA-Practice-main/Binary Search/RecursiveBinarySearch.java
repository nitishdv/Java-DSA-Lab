public class RecursiveBinarySearch {

    public static int binarySearch(int[] arr, int start, int end, int target) {
        if (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == target) return mid;
            else if (arr[mid] < target) return binarySearch(arr, mid + 1, end, target);
            else return binarySearch(arr, start, mid - 1, target);
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {12, 31, 33, 45, 67, 78, 99, 999};
        int target = 45;
        System.out.println("Found at index " + binarySearch(arr, 0, arr.length - 1, target));
    }
}
