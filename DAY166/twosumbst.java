import java.util.*;
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int val) {
        this.val=val;
    }
}
class Solution {
    HashSet<Integer> set=new HashSet<>();
    public boolean findTarget(TreeNode root,int k) {
        if(root==null) {
            return false;
        }
        int complement=k-root.val;
        if(set.contains(complement)) {
            return true;
        }
        set.add(root.val);
        return findTarget(root.left,k)||findTarget(root.right,k);
    }
}
public class twosumbst { // TC O(n) SC O(n)
    static TreeNode buildTree(String arr[]) {
        if(arr.length==0||arr[0].equals("null")) {
            return null;
        }
        TreeNode root=new TreeNode(Integer.parseInt(arr[0]));
        Queue<TreeNode> queue=new LinkedList<>();
        queue.add(root);
        int i=1;
        while(!queue.isEmpty()&&i<arr.length) {
            TreeNode current=queue.poll();
            if(!arr[i].equals("null")) {
                current.left=new TreeNode(Integer.parseInt(arr[i]));
                queue.add(current.left);
            }
            i++;
            if(i<arr.length&&!arr[i].equals("null")) {
                current.right=new TreeNode(Integer.parseInt(arr[i]));
                queue.add(current.right);
            }
            i++;
        }
        return root;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String arr[]=new String[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.next();
        }
        TreeNode root=buildTree(arr);
        int k=sc.nextInt();
        Solution obj=new Solution();
        System.out.println(obj.findTarget(root,k));
        sc.close();
    }
}