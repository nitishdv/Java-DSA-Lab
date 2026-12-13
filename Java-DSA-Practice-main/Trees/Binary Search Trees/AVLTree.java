public class AVLTree {
    static class Node {
        int data;
        int height = 1;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    public static int height(Node node) {
        if (node == null) return 0;
        return node.height;
    }

    static void updateHeight(Node node) {
        node.height = 1 + Math.max(height(node.left), height(node.right));
    }

    static Node rotateRight(Node root) {
        Node newRoot = root.left;
        root.left = newRoot.right;
        newRoot.right = root;
        // Update the lower node before its new parent.
        updateHeight(root);
        updateHeight(newRoot);
        return newRoot;
    }

    static Node rotateLeft(Node root) {
        Node newRoot = root.right;
        root.right = newRoot.left;
        newRoot.left = root;
        updateHeight(root);
        updateHeight(newRoot);
        return newRoot;
    }

    public static Node insert(Node root, int key) {
        if (root == null) return new Node(key);
        if (key < root.data) {
            root.left = insert(root.left, key);
        } else if (key > root.data) {
            root.right = insert(root.right, key);
        } else {
            return root;
        }
        updateHeight(root);
        int balance = height(root.left) - height(root.right);

        // For a left-right or right-left bend, straighten the child first.
        if (balance > 1) {
            if (key > root.left.data) root.left = rotateLeft(root.left);
            return rotateRight(root);
        }
        if (balance < -1) {
            if (key < root.right.data) root.right = rotateRight(root.right);
            return rotateLeft(root);
        }
        return root;
    }

    public static void preorder(Node root) {
        if (root == null) return;
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void main(String[] args) {
        Node root = null;
        int[] values = {10, 20, 30, 40, 50, 25};
        for (int value : values) root = insert(root, value);
        preorder(root);
        System.out.println();
    }
}
