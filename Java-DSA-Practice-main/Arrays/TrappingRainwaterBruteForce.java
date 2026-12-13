public class TrappingRainwaterBruteForce {

    public static int trappedWater(int[] height, int n) {
        int totalWater = 0;
        // A bar at either end cannot trap water.
        for (int i = 1; i < n - 1; i++) {
            int left = height[i];
            for (int j = 0; j < i; j++) {
                left = Math.max(left, height[j]);
            }
            int right = height[i];
            for (int j = i + 1; j < n; j++) {
                right = Math.max(right, height[j]);
            }
            totalWater += Math.min(left, right) - height[i];
        }
        return totalWater;
    }

    public static void main(String[] args) {
        int[] height = {4, 2, 0, 6, 3, 2, 5};
        int n = height.length;
        System.out.println(trappedWater(height, n));
    }
}
