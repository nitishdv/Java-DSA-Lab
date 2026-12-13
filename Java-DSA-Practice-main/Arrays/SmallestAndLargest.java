public class SmallestAndLargest {

    public static int findLargest(int[] num) {
        int large = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        for (int i = 0; i < num.length; i++) {
            if (num[i] > large) large = num[i];
            if (num[i] < smallest) smallest = num[i];
        }
        System.out.println("Smallest number = " + smallest);
        return large;
    }

    public static void main(String[] args) {
        int[] num = {10, 2, 6, 3, 5};
        System.out.println("Largest number = " + findLargest(num));
    }
}
