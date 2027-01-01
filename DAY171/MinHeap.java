import java.util.*;
public class MinHeap {
    ArrayList<Integer> heap=new ArrayList<>();
    public void initializeHeap() { // TC O(1) SC O(1)
        heap.clear();
    }
    public void insert(int key) { // TC O(logn) SC O(1)
        heap.add(key);
        int ind=heap.size()-1;
        while(ind>0) {
            int parent=(ind-1)/2;
            if(heap.get(ind)<heap.get(parent)) {
                int temp=heap.get(ind);
                heap.set(ind,heap.get(parent));
                heap.set(parent,temp);
                ind=parent;
            }
            else {
                break;
            }
        }
    }
    public int getMin() { // TC O(1) SC O(1)
        return heap.get(0);
    }
    public void extractMin() { // TC O(logn) SC O(1)
        int n=heap.size();
        if(n==0) {
            return;
        }
        heap.set(0,heap.get(n-1));
        heap.remove(n-1);
        int ind=0;
        n=heap.size();
        while(true) {
            int left=2*ind+1;
            int right=2*ind+2;
            int smallest=ind;
            if(left<n&&heap.get(left)<heap.get(smallest)) {
                smallest=left;
            }
            if(right<n&&heap.get(right)<heap.get(smallest)) {
                smallest=right;
            }
            if(smallest!=ind) {
                int temp=heap.get(ind);
                heap.set(ind,heap.get(smallest));
                heap.set(smallest,temp);
                ind=smallest;
            }
            else {
                break;
            }
        }
    }
    public int heapSize() { // TC O(1) SC O(1)
        return heap.size();
    }
    public boolean isEmpty() { // TC O(1) SC O(1)
        return heap.isEmpty();
    }
    public void changeKey(int index,int new_val) { // TC O(logn) SC O(1)
        heap.set(index,new_val);
        if(index>0&&heap.get(index)<heap.get((index-1)/2)) {
            while(index>0) {
                int parent=(index-1)/2;
                if(heap.get(index)<heap.get(parent)) {
                    int temp=heap.get(index);
                    heap.set(index,heap.get(parent));
                    heap.set(parent,temp);
                    index=parent;
                }
                else {
                    break;
                }
            }
        }
        else {
            int n=heap.size();
            while(true) {
                int left=2*index+1;
                int right=2*index+2;
                int smallest=index;
                if(left<n&&heap.get(left)<heap.get(smallest)) {
                    smallest=left;
                }
                if(right<n&&heap.get(right)<heap.get(smallest)) {
                    smallest=right;
                }
                if(smallest!=index) {
                    int temp=heap.get(index);
                    heap.set(index,heap.get(smallest));
                    heap.set(smallest,temp);
                    index=smallest;
                }
                else {
                    break;
                }
            }
        }
    }
    public static void main(String args[]) {
        Scanner sc=new Scanner(System.in);
        MinHeap obj=new MinHeap();
        int q=sc.nextInt();
        ArrayList<Object> result=new ArrayList<>();
        while(q-->0) {
            String operation=sc.next();
            switch(operation) {
                case "initializeHeap":
                    obj.initializeHeap();
                    result.add(null);
                    break;
                case "insert":
                    int key=sc.nextInt();
                    obj.insert(key);
                    result.add(null);
                    break;
                case "getMin":
                    result.add(obj.getMin());
                    break;
                case "extractMin":
                    obj.extractMin();
                    result.add(null);
                    break;
                case "heapSize":
                    result.add(obj.heapSize());
                    break;
                case "isEmpty":
                    result.add(obj.isEmpty()?1:0);
                    break;
                case "changeKey":
                    int index=sc.nextInt();
                    int new_val=sc.nextInt();
                    obj.changeKey(index,new_val);
                    result.add(null);
                    break;
            }
        }
        System.out.println(result);
        sc.close();
    }
}