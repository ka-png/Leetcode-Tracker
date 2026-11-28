class Solution {
    public List<String> letterCombinations(String digits) {
        String[] keypad = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

        List<String> ans = new ArrayList<>();
        helper("", ans, keypad, 0, digits);
        return ans;
    }
    private static void helper(String str, List<String> ans, String[] keypad, int idx, String digits) {
        if(digits.length() == idx) {
            ans.add(str);
            return;
        }
        int num = digits.charAt(idx) - '0';
        String key = keypad[num];
        for(int i=0; i<key.length(); i++) {
            helper(str + key.charAt(i), ans, keypad, idx + 1, digits);
        }
    }
}