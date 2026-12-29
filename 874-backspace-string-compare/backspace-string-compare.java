class Solution {
    private String backSpaceText(String str) {
        StringBuilder sb = new StringBuilder("");
        Deque<Character> stack = new ArrayDeque<>();

        for(char c : str.toCharArray()) {
            if(c=='#' && !stack.isEmpty())
                stack.pop();
            else if(c != '#')
                stack.push(c);
        }

        while(!stack.isEmpty()) {
            sb.append(stack.pop());
        }
        return sb.reverse().toString();
    }
    public boolean backspaceCompare(String s, String t) {
        String s1 = backSpaceText(s);
        String s2 = backSpaceText(t);

        return s1.equals(s2);
    }
}