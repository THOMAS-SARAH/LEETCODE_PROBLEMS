class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        
        // Iterate through all odd indices
        for (int i = 1; i < arr.length; i += 2) {
            // Convert digit char to integer value and add to the preceding character
            int shiftAmount = arr[i] - '0';
            arr[i] = (char) (arr[i - 1] + shiftAmount);
        }
        
        return new String(arr);
    }
}