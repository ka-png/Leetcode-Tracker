class Solution {
    public int lengthOfLastWord(String s) {
        String str = s.trim();
        int ans = 0;

        for(int i=str.length()-1; i>=0; i--) {
            if(str.charAt(i) == ' ')
                break;
            else
                ans++;
        }
        return ans;
    }
}