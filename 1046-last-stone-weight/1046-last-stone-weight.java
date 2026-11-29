import java.util.*;
class Solution {
    public int lastStoneWeight(int[] stones) {
        ArrayList<Integer> a = new ArrayList<>();
        for (int i : stones) {
            a.add(i);
        }
        while (a.size() > 1) {
            Collections.sort(a);
            int p = a.get(a.size() - 1);
            int q = a.get(a.size() - 2);
            a.remove(a.size() - 1);
            a.remove(a.size() - 1);
            if (p != q) {
                a.add(p - q);
            }
        }
        return a.isEmpty() ? 0 : a.get(0);
    }
}