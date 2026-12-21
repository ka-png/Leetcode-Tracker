class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int sum=0;
        for (int num : nums)
            sum += num;

        int maxSum = nums[0], minSum = nums[0];
        int currMinSum = nums[0], currMaxSum = nums[0];
        for(int i=1; i<nums.length; i++) {
            int v1 = nums[i];
            int v2 = currMaxSum + v1;

            currMaxSum = Math.max(v1, v2);
            maxSum = Math.max(currMaxSum, maxSum);

            int v3 = currMinSum + v1;
            currMinSum = Math.min(v1, v3);
            minSum = Math.min(currMinSum, minSum);
        }

        if(maxSum < 0)
            return maxSum;

        return Math.max(maxSum, sum-minSum);
    }
}