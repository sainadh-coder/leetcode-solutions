class Solution {
    public int waysToMakeFair(int[] nums) {
        int leftEven = 0;
        int leftOdd = 0;
        int rightEven = 0;
        int rightOdd = 0;
        for(int i = 0; i < nums.length; i++) {
            if(i % 2 == 0) {
                rightEven += nums[i];
            }
            else {
                rightOdd += nums[i];
            }
        }
        int count = 0;
        for(int i = 0; i < nums.length; i++) {
            if(i % 2 == 0) {
                rightEven -= nums[i];
            }
            else {
                rightOdd -= nums[i];
            }
            int evenSum = leftEven + rightOdd;
            int oddSum = leftOdd + rightEven;
            if(evenSum == oddSum) {
                count++;
            }
            if(i % 2 == 0) {
                leftEven += nums[i];
            }
            else {
                leftOdd += nums[i];
            }
        }
        return count;
    }
}
