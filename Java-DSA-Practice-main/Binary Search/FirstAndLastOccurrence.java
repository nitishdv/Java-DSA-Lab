public class FirstAndLastOccurrence {

    public static int findOccurrence(int[] arr, int target, boolean findFirst) {
        int left = 0;
        int right = arr.length - 1;
        int result = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] < target) {
                left = mid + 1;
            } else if (arr[mid] > target) {
                right = mid - 1;
            } else {
                // Save the match and keep looking for an earlier or later one.
                result = mid;
                if (findFirst) right = mid - 1;
                else left = mid + 1;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {12, 21, 33, 33, 33, 33, 33, 45, 56, 65, 67, 69, 99, 900};
        int target = 33;
        System.out.println("First index = " + findOccurrence(arr, target, true));
        System.out.println("Last index = " + findOccurrence(arr, target, false));
    }
}
