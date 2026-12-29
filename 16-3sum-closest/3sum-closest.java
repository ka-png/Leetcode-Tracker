class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int minDiff = Integer.MAX_VALUE;

        Arrays.sort(nums);
        int ans = nums[0]+nums[1]+nums[2];
        for(int i=0; i<nums.length-2; i++) {
            if(i>0 && nums[i]==nums[i-1])
                continue;
            int j=i+1, k=nums.length-1;
            while(j<k) {
                int sum = nums[i]+nums[j]+nums[k];
                int currDiff = Math.abs(target-sum);
                if(currDiff < minDiff) {
                    minDiff = currDiff;
                    ans = sum;
                }
                if(target == sum) {
                    return sum;
                }
                if(target < sum) {
                    k--;
                }
                else if(target > sum) {
                    j++;
                }
            }
        }
        return ans;
    }
}