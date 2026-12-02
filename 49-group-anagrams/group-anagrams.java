class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // Map to store frequency count as key and list of anagrams as value
        Map<String, List<String>> map = new HashMap<>();
        
        for (String s : strs) {
            // Count frequency of each character
            int[] count = new int[26];
            for (char c : s.toCharArray()) {
                count[c - 'a']++;
            }
            
            // Use a separator to distinguish counts (e.g., 1,10 vs 11,0)
            String key = Arrays.toString(count);
            
            // Add string to its anagram group
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        
        return new ArrayList<>(map.values());
    }
}