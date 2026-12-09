class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character, Set<Character>> map = new HashMap<>();
        for (int i = 0; i < mappings.length; i++) {
            map.computeIfAbsent(mappings[i][0], k -> new HashSet<>()).add(mappings[i][1]);
        }
        int n = s.length();
        int m = sub.length();
        for (int i = 0; i <= n - m; i++) {
            boolean isMatch = true;
            for (int j = 0; j < m; j++) {
                char sChar = s.charAt(i + j);
                char subChar = sub.charAt(j);
                if (sChar != subChar && (!map.containsKey(subChar) || !map.get(subChar).contains(sChar))) {
                    isMatch = false;
                    break;
                }
            }
            if (isMatch) {
                return true;
            }
        }
        return false;
    }
}