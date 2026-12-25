import java.util.*;
class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int val) {
        this.val = val;
    }
}
public class findsucpred { // TC O(h) SC O(1)
    static int[] findPredecessorSuccessor(TreeNode root, int key) {
        int predecessor = -1;
        int successor = -1;
        TreeNode current = root;
        while (current != null) {
            if (current.val < key) {
                predecessor = current.val;
                current = current.right;
            }
            else {
                current = current.left;
            }
        }
        current = root;
        while (current != null) {
            if (current.val > key) {
                successor = current.val;
                current = current.left;
            }
            else {
                current = current.right;
            }
        }
        return new int[]{predecessor, successor};
    }
    static TreeNode insert(TreeNode root, int val) {
        if (root == null) {
            return new TreeNode(val);
        }
        if (val < root.val) {
            root.left = insert(root.left, val);
        }
        else {
            root.right = insert(root.right, val);
        }
        return root;
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        TreeNode root = null;
        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            root = insert(root, val);
        }
        int key = sc.nextInt();
        int result[] = findPredecessorSuccessor(root, key);
        System.out.println(Arrays.toString(result));
        sc.close();
    }
}