class Solution {
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        if (n <= 1) {
            return 0;
        }

        int[] digitSums = new int[n];
        for (int idx = 0; idx < n; idx++) {
            digitSums[idx] = sumOfDigits(nums[idx]);
        }

        long[] freq = new long[82];
        long ans = 0;

        for (int j = 0; j < n; j++) {
            int eligibleIdx = j - d;
            if (eligibleIdx >= 0) {
                freq[digitSums[eligibleIdx]]++;
            }
            ans += freq[digitSums[j]];
        }

        return ans;
    }

    private int sumOfDigits(int num) {
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }
}