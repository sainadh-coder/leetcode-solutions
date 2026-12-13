import java.util.Arrays;
class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int[] arr = nums;
        int n = arr.length;
        if (n <= 1) {
            return n;
        }

        int minVal = arr[0];
        int maxVal = arr[0];
        for (int val : arr) {
            if (val < minVal) {
                minVal = val;
            }
            if (val > maxVal) {
                maxVal = val;
            }
        }

        boolean[] isPrime = sievePrimes(maxVal - minVal);
        int[] dp = new int[n];
        Arrays.fill(dp, 1);

        int best = 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                int diff = Math.abs(arr[i] - arr[j]);
                if (isPrime[diff]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            best = Math.max(best, dp[i]);
        }

        return best;
    }

    private boolean[] sievePrimes(int limit) {
        boolean[] prime = new boolean[limit + 1];
        Arrays.fill(prime, true);
        if (limit >= 0) {
            prime[0] = false;
        }
        if (limit >= 1) {
            prime[1] = false;
        }

        for (int p = 2; (long) p * p <= limit; p++) {
            if (prime[p]) {
                for (long multiple = (long) p * p; multiple <= limit; multiple += p) {
                    prime[(int) multiple] = false;
                }
            }
        }
        return prime;
    }
}