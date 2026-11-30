import java.util.PriorityQueue;
class Solution {
    public int eatenApples(int[] apples, int[] days) {
        int n = apples.length;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        int eaten = 0;
        int day = 0;
        while (day < n || !pq.isEmpty()) {
            if (day < n && apples[day] > 0) {
                pq.offer(new int[]{day + days[day], apples[day]});
            }
            while (!pq.isEmpty() && pq.peek()[0] <= day) {
                pq.poll();
            }
            if (!pq.isEmpty()) {
                int[] batch = pq.peek();
                batch[1]--;
                eaten++;
                if (batch[1] == 0) {
                    pq.poll();
                }
            }
            day++;
        }
        return eaten;
    }
}