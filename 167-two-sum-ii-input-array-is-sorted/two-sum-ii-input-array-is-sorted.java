class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int[] res = new int[2];
        int n = numbers.length;
        int i=0, j=n-1;
        while(i < j) {
            if(i>0 && numbers[i-1]==numbers[i]) {
                i++;
                continue;
            }
            if(j<n-1 && numbers[j+1]==numbers[j]) {
                j--;
                continue;
            }

            if(numbers[i]+numbers[j]==target) {
                res[0] = i+1;
                res[1] = j+1;
                break;
            } else if(numbers[i]+numbers[j] < target) {
                i++;
            }
            else {
                j--;
            }
        }
        return res;
    }
}