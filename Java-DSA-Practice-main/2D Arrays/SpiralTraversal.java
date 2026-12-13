public class SpiralTraversal {

    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;
        System.out.println("Spiral order");
        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) {
                System.out.print(matrix[top][i] + " ");
            }
            for (int i = top + 1; i <= bottom; i++) {
                System.out.print(matrix[i][right] + " ");
            }
            if (top + 1 <= bottom) {
                for (int i = right - 1; i >= left; i--) {
                    System.out.print(matrix[bottom][i] + " ");
                }
            }
            if (left + 1 <= right) {
                for (int i = bottom - 1; i > top; i--) {
                    System.out.print(matrix[i][left] + " ");
                }
            }
            top++;
            bottom--;
            left++;
            right--;
        }
    }
}
