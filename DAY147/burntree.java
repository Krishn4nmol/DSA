import java.util.*;
class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int val) {
        this.val = val;
    }
}
public class burntree { // TC O(n) SC O(n)
    static Map<TreeNode, TreeNode> parent = new HashMap<>();
    static void markParents(TreeNode root) {
        if (root == null) {
            return;
        }
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            TreeNode curr = q.poll();
            if (curr.left != null) {
                parent.put(curr.left, curr);
                q.add(curr.left);
            }
            if (curr.right != null) {
                parent.put(curr.right, curr);
                q.add(curr.right);
            }
        }
    }
    static TreeNode findNode(TreeNode root, int target) {
        if (root == null) {
            return null;
        }
        if (root.val == target) {
            return root;
        }
        TreeNode left = findNode(root.left, target);
        if (left != null) {
            return left;
        }
        return findNode(root.right, target);
    }
    static int timeToBurnTree(TreeNode root, int target) {
        if (root == null) {
            return 0;
        }
        parent.clear();
        markParents(root);
        TreeNode targetNode = findNode(root, target);
        if (targetNode == null) {
            return 0;
        }
        Queue<TreeNode> q = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();
        q.add(targetNode);
        visited.add(targetNode);
        int time = 0;
        while (!q.isEmpty()) {
            int size = q.size();
            boolean burnedNewNode = false;
            for (int i = 0; i < size; i++) {
                TreeNode curr = q.poll();
                if (curr.left != null && !visited.contains(curr.left)) {
                    q.add(curr.left);
                    visited.add(curr.left);
                    burnedNewNode = true;
                }
                if (curr.right != null && !visited.contains(curr.right)) {
                    q.add(curr.right);
                    visited.add(curr.right);
                    burnedNewNode = true;
                }
                TreeNode par = parent.get(curr);
                if (par != null && !visited.contains(par)) {
                    q.add(par);
                    visited.add(par);
                    burnedNewNode = true;
                }
            }
            if (burnedNewNode) {
                time++;
            }
        }
        return time;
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
        int target = sc.nextInt();
        TreeNode root = buildTree(arr);
        System.out.println(timeToBurnTree(root, target));
        sc.close();
    }
}
