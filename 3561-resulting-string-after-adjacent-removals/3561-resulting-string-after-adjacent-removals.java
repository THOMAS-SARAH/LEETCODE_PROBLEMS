class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            
            if (sb.length() > 0 && isConsecutive(sb.charAt(sb.length() - 1), curr)) {
                sb.deleteCharAt(sb.length() - 1);
            } else {
                sb.append(curr);
            }
        }
        
        return sb.toString();
    }
    
    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25; // diff == 25 handles circular 'a' and 'z'
    }
}