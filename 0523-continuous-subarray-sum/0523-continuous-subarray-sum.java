import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0, -1);

        long prefixSum = 0;
        for (int j = 0; j < nums.length; j++) {
            prefixSum += nums[j];
            int rem = (int) (prefixSum % k);

            if (firstIndex.containsKey(rem)) {
                if (j - firstIndex.get(rem) >= 2) {
                    return true;
                }
            } else {
                firstIndex.put(rem, j);
            }
        }

        return false;
    }
}