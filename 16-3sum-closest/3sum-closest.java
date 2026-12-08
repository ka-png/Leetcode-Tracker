class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int minDiff = Integer.MAX_VALUE;

        Arrays.sort(nums);
        int ans = nums[0] + nums[1] + nums[2];

        int n = nums.length;

        for (int i = 0; i < n - 2; i++) {
            if(i > 0 && nums[i]==nums[i-1])
                continue;

            int left = i + 1, right = n - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                int currDiff = Math.abs(sum - target);
                if (currDiff < minDiff) {
                    ans = sum;
                    minDiff = currDiff;
                }
                if(target == sum) {
                    return sum;
                }
                if(target < sum) {
                    right--;
                }
                else if(target > sum) {
                    left++;
                }
            }
        }
        return ans;
    }
}