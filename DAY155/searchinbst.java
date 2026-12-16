import java.util.*;
class TreeNode {
    int val;
    TreeNode left,right;
    TreeNode(int val) {
        this.val=val;
    }
}
public class searchinbst { // TC O(h) SC O(h)
    static TreeNode searchBST(TreeNode root,int val) {
        if(root==null || root.val==val) {
            return root;
        }
        if(val<root.val) {
            return searchBST(root.left,val);
        }
        return searchBST(root.right,val);
    }
    static List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> ans=new ArrayList<>();
        if(root==null) {
            return ans;
        }
        ans.add(root.val);
        ans.addAll(preorderTraversal(root.left));
        ans.addAll(preorderTraversal(root.right));
        return ans;
    }
    static TreeNode buildTree(String arr[]) {
        if(arr.length==0 || arr[0].equals("null")) {
            return null;
        }
        TreeNode root=new TreeNode(Integer.parseInt(arr[0]));
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        int i=1;
        while(!q.isEmpty() && i<arr.length) {
            TreeNode curr=q.poll();
            if(i<arr.length && !arr[i].equals("null")) {
                curr.left=new TreeNode(Integer.parseInt(arr[i]));
                q.add(curr.left);
            }
            i++;
            if(i<arr.length && !arr[i].equals("null")) {
                curr.right=new TreeNode(Integer.parseInt(arr[i]));
                q.add(curr.right);
            }
            i++;
        }
        return root;
    }
    public static void main(String args[]) {
        Scanner sc=new Scanner(System.in);
        String arr[]=sc.nextLine().trim().split("\\s+");
        int val=sc.nextInt();
        TreeNode root=buildTree(arr);
        TreeNode ans=searchBST(root,val);
        System.out.println(preorderTraversal(ans));
        sc.close();
    }
}