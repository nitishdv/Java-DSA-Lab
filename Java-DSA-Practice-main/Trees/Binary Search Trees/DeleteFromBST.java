public class DeleteFromBST {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static Node insertBST(Node root, int val) {
        if (root == null) {
            return new Node(val);
        }
        if (root.data > val) {
            root.left = insertBST(root.left, val);
        } else {
            root.right = insertBST(root.right, val);
        }
        return root;
    }

    public static void inOrder(Node root) {
        if (root == null) {
            return;
        }
        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }

    public static Node deleteBST(Node root, int val) {
        if (root == null) return null;
        if (root.data > val) {
            root.left = deleteBST(root.left, val);
        } else if (root.data < val) {
            root.right = deleteBST(root.right, val);
        } else {
            if (root.left == null && root.right == null) {
                return null;
            }
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }

            // With two children, replace the deleted value with the smallest one on the right.
            Node successor = findInorderSuccessor(root.right);
            root.data = successor.data;
            root.right = deleteBST(root.right, successor.data);
        }
        return root;
    }

    public static Node findInorderSuccessor(Node root) {
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }

    public static void printInRange(Node root, int k1, int k2) {
        if (root == null) {
            return;
        }
        if (root.data > k1) {
            printInRange(root.left, k1, k2);
        }
        if (root.data >= k1 && root.data <= k2) {
            System.out.print(root.data + " ");
        }
        if (root.data < k2) {
            printInRange(root.right, k1, k2);
        }
    }

    public static void main(String[] args) {
        int[] values = {8, 5, 3, 1, 4, 6, 10, 11, 14};
        Node root = null;
        for (int i = 0; i < values.length; i++) {
            root = insertBST(root, values[i]);
        }
        inOrder(root);
        System.out.println();
        root = deleteBST(root, 5);
        System.out.print("After deleting 5 = ");
        inOrder(root);
        System.out.println();
        System.out.print("Values from 5 to 12 = ");
        printInRange(root, 5, 12);
        System.out.println();
    }
}
