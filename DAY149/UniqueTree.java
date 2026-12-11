import java.util.*;
public class UniqueTree { // TC O(1) SC O(1)
    static boolean isPossible(int a, int b) {
        if (a == b) {
            return false;
        }
        if (a == 2 || b == 2) {
            return true;
        }
        return false;
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(isPossible(a, b));
        sc.close();
    }
}
