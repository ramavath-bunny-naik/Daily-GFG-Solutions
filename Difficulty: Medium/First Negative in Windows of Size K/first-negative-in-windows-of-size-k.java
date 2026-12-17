import java.util.*;

class Solution {
    static List<Integer> firstNegInt(int arr[], int k) {
        int n = arr.length;
        List<Integer> res = new ArrayList<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int i = 0; i < k; i++) {
            if (arr[i] < 0) {
                pq.add(i);
            }
        }
        res.add(pq.isEmpty() ? 0 : arr[pq.peek()]);

        for (int i = k; i < n; i++) {
            if (arr[i] < 0) {
                pq.add(i);
            }

            while (!pq.isEmpty() && pq.peek() <= i - k) {
                pq.poll();
            }

             res.add(pq.isEmpty() ? 0 : arr[pq.peek()]);

        }

        return res;
    }
}
