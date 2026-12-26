import java.util.*;
class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int val) {
        this.val = val;
    }
}
class BSTIterator1 {
    Stack<TreeNode> stack = new Stack<>();
    BSTIterator1(TreeNode root) {
        pushLeft(root);
    }
    void pushLeft(TreeNode root) {
        while (root != null) {
            stack.push(root);
            root = root.left;
        }
    }
    int next() {
        TreeNode current = stack.pop();
        int value = current.val;
        if (current.right != null) {
            pushLeft(current.right);
        }
        return value;
    }
    boolean hasNext() {
        return !stack.isEmpty();
    }
}
public class bstiterator { // TC O(h) SC O(h)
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
        BSTIterator1 iterator = new BSTIterator1(root);
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
        sc.close();
    }
}