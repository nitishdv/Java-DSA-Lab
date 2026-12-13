public class MinimumInRotatedArray {

    public static int findMin(int[] arr) {
        if (arr.length == 0) throw new IllegalArgumentException("The array is empty.");
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] > arr[right]) {
                left = mid + 1;
            } else if (arr[mid] < arr[right]) {
                right = mid;
            } else {
                right--;
            }
        }
        return arr[left];
    }

    public static void main(String[] args) {
        int[] arr = {3, 4, 1, 2};
        System.out.println(findMin(arr));
    }
}
