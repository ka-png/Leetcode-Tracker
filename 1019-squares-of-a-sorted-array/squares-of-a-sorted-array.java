class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;

        int[] ans = new int[n];
        int left = 0;
        int right = n-1;
        int pos = n-1;

        while(left <= right) {
            if(nums[left]*nums[left] < nums[right]*nums[right]) {
                ans[pos--] = nums[right]*nums[right];
                right--;
            } else {
                ans[pos--] = nums[left]*nums[left];
                left++;
            }
        }
        return ans;
    }
}