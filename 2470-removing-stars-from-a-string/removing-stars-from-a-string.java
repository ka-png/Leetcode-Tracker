class Solution {
    public String removeStars(String s) {
        Deque<Character> st = new ArrayDeque<>();

        for(int i=0; i<s.length(); i++) {
            if(s.charAt(i) == '*') {
                if(!st.isEmpty()) {
                    st.poll();
                    continue;
                } else {
                    continue;
                }
            }
            st.push(s.charAt(i));
        }

        StringBuilder res = new StringBuilder();
        while(!st.isEmpty()) {
            res.append(st.poll());
        }

        return res.reverse().toString();
    }
}