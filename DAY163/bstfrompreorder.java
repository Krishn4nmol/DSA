import java.util.*;
class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int val) {
        this.val = val;
    }
}
public class bstfrompreorder { // TC O(n) SC O(h)
    static int index = 0;
    static TreeNode bstFromPreorder(int preorder[]) {
        index = 0;
        return build(preorder, Long.MIN_VALUE, Long.MAX_VALUE);
    }
    static TreeNode build(int preorder[], long min, long max) {
        if (index == preorder.length) {
            return null;
        }
        int val = preorder[index];
        if (val <= min || val >= max) {
            return null;
        }
        TreeNode root = new TreeNode(val);
        index++;
        root.left = build(preorder, min, val);
        root.right = build(preorder, val, max);
        return root;
    }
    static void inorder(TreeNode root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.print(root.val + " ");
        inorder(root.right);
    }
    static void preorderTraversal(TreeNode root) {
        if (root == null) {
            return;
        }
        System.out.print(root.val + " ");
        preorderTraversal(root.left);
        preorderTraversal(root.right);
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int preorder[] = new int[n];
        for (int i = 0; i < n; i++) {
            preorder[i] = sc.nextInt();
        }
        TreeNode root = bstFromPreorder(preorder);
        System.out.print("Inorder: ");
        inorder(root);
        System.out.println();
        System.out.print("Preorder: ");
        preorderTraversal(root);
        sc.close();
    }
}