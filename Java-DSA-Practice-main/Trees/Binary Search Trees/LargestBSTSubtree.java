public class LargestBSTSubtree {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.right = null;
            this.left = null;
        }
    }

    static class Info {
        boolean isValidBST;
        int size;
        long min;
        long max;

        public Info(boolean isValidBST, int size, long min, long max) {
            this.isValidBST = isValidBST;
            this.size = size;
            this.min = min;
            this.max = max;
        }
    }

    private static int maxBST;

    public static int largestSize(Node root) {
        maxBST = 0;
        largestBST(root);
        return maxBST;
    }

    private static Info largestBST(Node root) {
        if (root == null) {
            return new Info(true, 0, Long.MAX_VALUE, Long.MIN_VALUE);
        }
        Info leftInfo = largestBST(root.left);
        Info rightInfo = largestBST(root.right);
        int size = leftInfo.size + rightInfo.size + 1;
        long min = Math.min(root.data, Math.min(leftInfo.min, rightInfo.min));
        long max = Math.max(root.data, Math.max(leftInfo.max, rightInfo.max));
        if (root.data <= leftInfo.max || root.data >= rightInfo.min) {
            return new Info(false, size, min, max);
        }
        if (leftInfo.isValidBST && rightInfo.isValidBST) {
            maxBST = Math.max(maxBST, size);
            return new Info(true, size, min, max);
        }
        return new Info(false, size, min, max);
    }

    public static void main(String[] args) {
        Node root = new Node(50);
        root.left = new Node(30);
        root.left.left = new Node(5);
        root.left.right = new Node(20);
        root.right = new Node(60);
        root.right.right = new Node(70);
        root.right.left = new Node(45);
        root.right.right.right = new Node(80);
        root.right.right.left = new Node(65);
        System.out.println("Largest BST size = " + largestSize(root));
    }
}
