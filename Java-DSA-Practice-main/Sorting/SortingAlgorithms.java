import java.util.ArrayList;
import java.util.Arrays;

public class SortingAlgorithms {

    public static void main(String[] args) {
        int[] original = {33, 3, 2, 1, 89, 90, 7};
        SortingAlgorithm algo = new SortingAlgorithm();
        System.out.println("Original array = " + Arrays.toString(original));
        // Give every algorithm the same unsorted input.
        int[] arr = original.clone();
        algo.bubbleSort(arr);
        System.out.println("Bubble sort = " + Arrays.toString(arr));
        arr = original.clone();
        algo.selectionSort(arr);
        System.out.println("Selection sort = " + Arrays.toString(arr));
        arr = original.clone();
        algo.insertionSort(arr);
        System.out.println("Insertion sort = " + Arrays.toString(arr));
        arr = original.clone();
        algo.mergeSort(arr, 0, arr.length - 1);
        System.out.println("Merge sort = " + Arrays.toString(arr));
    }
}

class SortingAlgorithm {

    void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean isSwap = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    isSwap = true;
                }
            }
            if (!isSwap) {
                break;
            }
        }
    }

    void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minPos = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[minPos] > arr[j]) {
                    minPos = j;
                }
            }
            int temp = arr[minPos];
            arr[minPos] = arr[i];
            arr[i] = temp;
        }
    }

    void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int curr = arr[i];
            int prev = i - 1;
            while (prev >= 0 && arr[prev] > curr) {
                arr[prev + 1] = arr[prev];
                prev--;
            }
            arr[prev + 1] = curr;
        }
    }

    void mergeSort(int[] arr, int start, int end) {
        if (start >= end) {
            return;
        }
        int mid = start + (end - start) / 2;
        mergeSort(arr, start, mid);
        mergeSort(arr, mid + 1, end);
        merge(arr, start, mid, end);
    }

    void merge(int[] arr, int start, int mid, int end) {
        ArrayList<Integer> list = new ArrayList<>();
        int index1 = start;
        int index2 = mid + 1;
        while (index1 <= mid && index2 <= end) {
            if (arr[index1] < arr[index2]) {
                list.add(arr[index1]);
                index1++;
            } else {
                list.add(arr[index2]);
                index2++;
            }
        }
        while (index1 <= mid) {
            list.add(arr[index1]);
            index1++;
        }
        while (index2 <= end) {
            list.add(arr[index2]);
            index2++;
        }
        int k = start;
        for (int i = 0; i < list.size(); i++) {
            arr[k++] = list.get(i);
        }
    }
}
