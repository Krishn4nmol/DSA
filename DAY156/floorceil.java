import java.util.*;
class TreeNode {
    int val;
    TreeNode left,right;
    TreeNode(int val) {
        this.val=val;
    }
}
public class floorceil { // TC O(h) SC O(1)
    static int floor(TreeNode root,int key) {
        int ans=-1;
        while(root!=null) {
            if(root.val==key) {
                return root.val;
            }
            if(root.val<key) {
                ans=root.val;
                root=root.right;
            } else {
                root=root.left;
            }
        }
        return ans;
    }
    static int ceil(TreeNode root,int key) {
        int ans=-1;
        while(root!=null) {
            if(root.val==key) {
                return root.val;
            }
            if(root.val>key) {
                ans=root.val;
                root=root.left;
            } else {
                root=root.right;
            }
        }
        return ans;
    }
    static int[] floorCeil(TreeNode root,int key) {
        return new int[]{floor(root,key),ceil(root,key)};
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
        int key=sc.nextInt();
        TreeNode root=buildTree(arr);
        int ans[]=floorCeil(root,key);
        System.out.println(Arrays.toString(ans));
        sc.close();
    }
}