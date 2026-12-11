import java.util.*;
class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int val) {
        this.val = val;
    }
}
public class preinbuild { // TC O(n) SC O(n)
    static int preIndex = 0;
    static Map<Integer, Integer> map = new HashMap<>();
    static TreeNode buildTree(int preorder[], int inorder[]) {
        preIndex = 0;
        map.clear();
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }
        return construct(preorder, 0, inorder.length - 1);
    }
    static TreeNode construct(int preorder[], int left, int right) {
        if (left > right) {
            return null;
        }
        int val = preorder[preIndex++];
        TreeNode root = new TreeNode(val);
        int mid = map.get(val);
        root.left = construct(preorder, left, mid - 1);
        root.right = construct(preorder, mid + 1, right);
        return root;
    }
    static void printLevelOrder(TreeNode root) {
        if (root == null) {
            System.out.println("[]");
            return;
        }
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        List<String> result = new ArrayList<>();
        while (!q.isEmpty()) {
            TreeNode curr = q.poll();
            if (curr == null) {
                result.add("null");
                continue;
            }
            result.add(String.valueOf(curr.val));
            q.add(curr.left);
            q.add(curr.right);
        }
        while (!result.isEmpty() &&
               result.get(result.size() - 1).equals("null")) {
            result.remove(result.size() - 1);
        }
        System.out.println(result);
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int preorder[] = new int[n];
        int inorder[] = new int[n];
        for (int i = 0; i < n; i++) {
            preorder[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            inorder[i] = sc.nextInt();
        }
        TreeNode root = buildTree(preorder, inorder);
        printLevelOrder(root);
        sc.close();
    }
}
