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
    int maxSize=0;
    public int largestBSTSubtree(TreeNode root) {
        helper(root);
        return maxSize;
    }
    int[] helper(TreeNode root) {
        if(root==null) {
            return new int[]{Integer.MAX_VALUE,Integer.MIN_VALUE,0};
        }
        int left[]=helper(root.left);
        int right[]=helper(root.right);
        if(left[1]<root.val&&root.val<right[0]) {
            int min=Math.min(root.val,left[0]);
            int max=Math.max(root.val,right[1]);
            int size=left[2]+right[2]+1;
            maxSize=Math.max(maxSize,size);
            return new int[]{min,max,size};
        }
        return new int[]{Integer.MIN_VALUE,Integer.MAX_VALUE,0};
    }
}
public class largestbst { // TC O(n) SC O(h)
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
        for(int i=0;i<n;i++) {
            arr[i]=sc.next();
        }
        TreeNode root=buildTree(arr);
        Solution obj=new Solution();
        System.out.println(obj.largestBSTSubtree(root));
        sc.close();
    }
}