import java.util.*;
public class MaxHeap {
    ArrayList<Integer> heap=new ArrayList<>();
    public void initializeHeap() { // TC O(1) SC O(1)
        heap.clear();
    }
    public void insert(int key) { // TC O(log n) SC O(1)
        heap.add(key);
        int ind=heap.size()-1;
        while(ind>0) {
            int parent=(ind-1)/2;
            if(heap.get(ind)>heap.get(parent)) {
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
    public int getMax() { // TC O(1) SC O(1)
        return heap.get(0);
    }

    public void extractMax() { // TC O(logn) SC O(1)
        int n=heap.size();
        if(n==0) {
            return;
        }
        heap.set(0,heap.get(n-1));
        heap.remove(n-1);
        n=heap.size();
        int ind=0;
        while(true) {
            int left=2*ind+1;
            int right=2*ind+2;
            int largest=ind;
            if(left<n&&heap.get(left)>heap.get(largest)) {
                largest=left;
            }
            if(right<n&&heap.get(right)>heap.get(largest)) {
                largest=right;
            }
            if(largest!=ind) {
                int temp=heap.get(ind);
                heap.set(ind,heap.get(largest));
                heap.set(largest,temp);
                ind=largest;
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
        if(index>0&&heap.get(index)>heap.get((index-1)/2)) {
            while(index>0) {
                int parent=(index-1)/2;
                if(heap.get(index)>heap.get(parent)) {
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
                int largest=index;
                if(left<n&&heap.get(left)>heap.get(largest)) {
                    largest=left;
                }
                if(right<n&&heap.get(right)>heap.get(largest)) {
                    largest=right;
                }
                if(largest!=index) {
                    int temp=heap.get(index);
                    heap.set(index,heap.get(largest));
                    heap.set(largest,temp);
                    index=largest;
                }
                else {
                    break;
                }
            }
        }
    }
    public static void main(String args[]) {
        Scanner sc=new Scanner(System.in);
        MaxHeap obj=new MaxHeap();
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
                case "getMax":
                    result.add(obj.getMax());
                    break;
                case "extractMax":
                    obj.extractMax();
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