import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;

public class MaxFromSubArrays {
    static ArrayList<Integer> maxOfSubArrays(int[] arr, int k) {
        ArrayList<Integer> res = new ArrayList<>();
        Deque<Integer> q = new LinkedList<>();
        int pos = 0;
        int left = 0, right = k - 1;
        q.add(0);
        for (int i = 0; i < arr.length; i++) {
            if (!(i < k)) {
                left++;
                right++;
            }
            while (q.peekFirst() < left) {
                q.removeFirst();
            }

            if (arr[i] < arr[q.peekLast()]) {
                q.addLast(i);
            } else {
                while (!q.isEmpty() && arr[q.peekLast()] < arr[i]) {
                    q.removeLast();
                }
                q.addLast(i);
            }
            if (!(i < k - 1))
                res.add(arr[q.peekFirst()]);

        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr = {7, 2, 5, 1, 8, 3, 6, 4, 9};
        int k = 4;
        ArrayList<Integer> res = maxOfSubArrays(arr, k);
        System.out.println(res);
    }
}
