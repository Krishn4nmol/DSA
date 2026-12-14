import java.util.*;
class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int val) {
        this.val = val;
    }
}
public class postinbuild { // TC O(n) SC O(n)
    static int postIndex;
    static Map<Integer, Integer> map = new HashMap<>();
    static TreeNode buildTree(int inorder[], int postorder[]) {
        postIndex = postorder.length - 1;
        map.clear();
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }
        return construct(postorder, 0, inorder.length - 1);
    }
    static TreeNode construct(int postorder[], int left, int right) {
        if (left > right) {
            return null;
        }
        int val = postorder[postIndex--];
        TreeNode root = new TreeNode(val);
        int mid = map.get(val);
        root.right = construct(postorder, mid + 1, right);
        root.left = construct(postorder, left, mid - 1);
        return root;
    }
    static void printLevelOrder(TreeNode root) {
        if (root == null) {
            System.out.println("[]");
            return;
        }
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        List<String> ans = new ArrayList<>();
        while (!q.isEmpty()) {
            TreeNode curr = q.poll();
            if (curr == null) {
                ans.add("null");
                continue;
            }
            ans.add(String.valueOf(curr.val));
            q.add(curr.left);
            q.add(curr.right);
        }
        while (!ans.isEmpty() &&
               ans.get(ans.size() - 1).equals("null")) {
            ans.remove(ans.size() - 1);
        }
        System.out.println(ans);
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int inorder[] = new int[n];
        int postorder[] = new int[n];
        for (int i = 0; i < n; i++) {
            inorder[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            postorder[i] = sc.nextInt();
        }
        TreeNode root = buildTree(inorder, postorder);
        printLevelOrder(root);
        sc.close();
    }
}