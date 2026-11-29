import java.util.*;
class Solution {
    public boolean isPossible(int[] target) {
        PriorityQueue<Long> pq =
            new PriorityQueue<>(Collections.reverseOrder());
        long sum = 0;
        for (int x : target) {
            pq.offer((long) x);
            sum += x;
        }
        if (target.length == 1) {
            return target[0] == 1;
        }
        while (true) {
            long max = pq.poll();
            long rest = sum - max;
            if (max == 1 || rest == 1) {
                return true;
            }
            if (rest == 0 || max <= rest) {
                return false;
            }
            long prev = max % rest;
            if (prev == 0) {
                return false;
            }
            sum = rest + prev;
            pq.offer(prev);
        }
    }
}