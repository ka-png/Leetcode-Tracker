class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;
        if(n==1)
            return intervals;
        
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));
        List<List<Integer>> ans = new ArrayList<>();

        int st1 = intervals[0][0];
        int end1 = intervals[0][1];

        for(int i=1; i<n; i++) 
        {
            int st2 = intervals[i][0];
            int end2 = intervals[i][1];

            if(st2 <= end1) {
                st1 = st1;
                end1 = Math.max(end1, end2);
                continue;
            }
            // List<Integer> temp = Arrays.asList(st1, end1);
            // temp.add(st1);
            // temp.add(end1);
            ans.add(Arrays.asList(st1, end1));

            st1 = st2;
            end1 = end2;
        }
        // List<Integer> temp = Arrays.asList(st1, end1);
        // temp.add(st1);
        // temp.add(end1);
        ans.add(Arrays.asList(st1, end1));

        int[][] res = new int[ans.size()][2];
        for(int i=0;i < ans.size(); i++) 
        {
            res[i][0] = ans.get(i).get(0);
            res[i][1] = ans.get(i).get(1);
        }
        return res;
    }
}