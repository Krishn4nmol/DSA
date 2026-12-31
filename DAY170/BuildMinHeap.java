import java.util.*;
public class BuildMinHeap {
    static void buildMinHeap(int nums[]) { // TC O(n) SC O(logn)
        int n=nums.length;
        for(int i=(n/2)-1;i>=0;i--) {
            heapify(nums,n,i);
        }
    }
    static void heapify(int nums[],int n,int ind) { // TC O(logn) SC O(logn)
        int smallest=ind;
        int left=2*ind+1;
        int right=2*ind+2;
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
            heapify(nums,n,smallest);
        }
    }
    public static void main(String args[]) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int nums[]=new int[n];
        for(int i=0;i<n;i++) {
            nums[i]=sc.nextInt();
        }
        buildMinHeap(nums);
        System.out.println(Arrays.toString(nums));
        sc.close();
    }
}