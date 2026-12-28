import java.util.*;
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int val) {
        this.val=val;
    }
}
class Solution { // TC O(n) SC O(h)
    TreeNode first=null;
    TreeNode second=null;
    TreeNode prev=null;
    public void recoverTree(TreeNode root) {
        inorder(root);
        int temp=first.val;
        first.val=second.val;
        second.val=temp;
    }
    void inorder(TreeNode root) {
        if(root==null) {
            return;
        }
        inorder(root.left);
        if(prev!=null&&prev.val>root.val) {
            if(first==null) {
                first=prev;
            }
            second=root;
        }
        prev=root;
        inorder(root.right);
    }
}
public class recoverbst {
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
    static void levelOrder(TreeNode root) {
        if(root==null) {
            return;
        }
        Queue<TreeNode> queue=new LinkedList<>();
        queue.add(root);
        while(!queue.isEmpty()) {
            TreeNode current=queue.poll();
            System.out.print(current.val+" ");
            if(current.left!=null) {
                queue.add(current.left);
            }
            if(current.right!=null) {
                queue.add(current.right);
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String arr[]=new String[n];
        for(int i=0;i<n;i++) {
            arr[i]=sc.next();
        }
        TreeNode root=buildTree(arr);
        Solution obj=new Solution();
        obj.recoverTree(root);
        levelOrder(root);
        sc.close();
    }
}