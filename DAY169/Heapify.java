import java.util.*;
class Solution {
    public void heapify(int nums[],int ind,int val) {
        int n=nums.length;
        nums[ind]=val;
        if(ind>0&&nums[ind]<nums[(ind-1)/2]) {
            while(ind>0) {
                int parent=(ind-1)/2;
                if(nums[ind]<nums[parent]) {
                    int temp=nums[ind];
                    nums[ind]=nums[parent];
                    nums[parent]=temp;
                    ind=parent;
                }
                else {
                    break;
                }
            }
        }
        else {
            while(true) {
                int left=2*ind+1;
                int right=2*ind+2;
                int smallest=ind;
                if(left<n&&nums[left]<nums[smallest]) {
                    smallest=left;
                }
                if(right<n&&nums[right]<nums[smallest]) {
                    smallest=right;
                }
                if(smallest!=ind) {
                    int temp=nums[ind];
                    nums[ind]=nums[smallest];
                    nums[smallest]=temp;
                    ind=smallest;
                }
                else {
                    break;
                }
            }
        }
    }
}
public class Heapify { // TC O(logn) SC O(1)
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int nums[]=new int[n];
        for(int i=0;i<n;i++) {
            nums[i]=sc.nextInt();
        }
        int ind=sc.nextInt();
        int val=sc.nextInt();
        Solution obj=new Solution();
        obj.heapify(nums,ind,val);
        System.out.println(Arrays.toString(nums));
        sc.close();
    }
}