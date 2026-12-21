import java.util.*;
class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int val) {
        this.val = val;
    }
}
public class kthsmallestlargest { // TC O(h+k) SC O(h)
    static int count;
    static int kthSmallest(TreeNode root, int k) {
        if (root == null) {
            return -1;
        }
        int left = kthSmallest(root.left, k);
        if (left != -1) {
            return left;
        }
        count++;
        if (count == k) {
            return root.val;
        }
        return kthSmallest(root.right, k);
    }
    static int kthLargest(TreeNode root, int k) {
        if (root == null) {
            return -1;
        }
        int right = kthLargest(root.right, k);
        if (right != -1) {
            return right;
        }
        count++;
        if (count == k) {
            return root.val;
        }
        return kthLargest(root.left, k);
    }
    static int[] kthSmallestLargest(TreeNode root, int k) {
        count = 0;
        int smallest = kthSmallest(root, k);
        count = 0;
        int largest = kthLargest(root, k);
        return new int[]{smallest, largest};
    }
    static TreeNode buildTree(String arr[]) {
        if (arr.length == 0 || arr[0].equals("null")) {
            return null;
        }
        TreeNode root = new TreeNode(Integer.parseInt(arr[0]));
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        int i = 1;
        while (!q.isEmpty() && i < arr.length) {
            TreeNode curr = q.poll();
            if (i < arr.length && !arr[i].equals("null")) {
                curr.left = new TreeNode(Integer.parseInt(arr[i]));
                q.add(curr.left);
            }
            i++;
            if (i < arr.length && !arr[i].equals("null")) {
                curr.right = new TreeNode(Integer.parseInt(arr[i]));
                q.add(curr.right);
            }
            i++;
        }
        return root;
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String arr[] = sc.nextLine().trim().split("\\s+");
        int k = sc.nextInt();
        TreeNode root = buildTree(arr);
        int ans[] = kthSmallestLargest(root, k);
        System.out.println(Arrays.toString(ans));
        sc.close();
    }
}