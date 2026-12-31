class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k==0)
            return 0;

        int ans = 0;
        int prod = 1;
        int low=0;
        for(int high=0; high < nums.length; high++) {
            prod *= nums[high];

            while(low <= high && prod >= k) {
                prod /= nums[low++];
            }
            ans += (high-low)+1;
        }
        return ans;
    }
}