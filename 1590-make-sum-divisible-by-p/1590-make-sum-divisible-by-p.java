import java.util.*;
class Solution {
    public int minSubarray(int[] nums, int p) {
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        int target = (int) (totalSum % p);
        if (target == 0) {
            return 0;
        }
        Map<Integer, Integer> lastIndex = new HashMap<>();
        lastIndex.put(0, -1); // Prefix sum 0 before index 0
        long prefixSum = 0;
        int minLen = nums.length;
        for (int i = 0; i < nums.length; i++) {
            prefixSum += nums[i];
            int currMod = (int) (prefixSum % p);
            int neededMod = (currMod - target + p) % p;
            if (lastIndex.containsKey(neededMod)) {
                minLen = Math.min(minLen, i - lastIndex.get(neededMod));
            }
            lastIndex.put(currMod, i);
        }
        return minLen == nums.length ? -1 : minLen;
    }
}