class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // Since characters are uppercase/lowercase English letters and digits,
        // ASCII size 128 is sufficient for O(1) lookup.
        boolean[][] canReplace = new boolean[128][128];
        
        // A character can always "replace" itself (0 replacements)
        for (int i = 0; i < 128; i++) {
            canReplace[i][i] = true;
        }
        
        // Populate valid mappings: old_i -> new_i
        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }
        
        int n = s.length();
        int m = sub.length();
        
        // Slide a window of length m across s
        for (int i = 0; i <= n - m; i++) {
            boolean match = true;
            for (int j = 0; j < m; j++) {
                char subChar = sub.charAt(j);
                char sChar = s.charAt(i + j);
                
                if (!canReplace[subChar][sChar]) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return true;
            }
        }
        
        return false;
    }
}