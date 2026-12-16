class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] pref = new int[n];
        int[] suff = new int[n];

        // Longest non-decreasing subarray ending at i
        pref[0] = 1;
        int maxLen = 1;
        for (int i = 1; i < n; i++) {
            pref[i] = (nums[i] >= nums[i - 1]) ? pref[i - 1] + 1 : 1;
            maxLen = Math.max(maxLen, pref[i]);
        }

        // Longest non-decreasing subarray starting at i
        suff[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            suff[i] = (nums[i] <= nums[i + 1]) ? suff[i + 1] + 1 : 1;
        }

        // Try replacing nums[i]
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                // Extend the subarray ending at i - 1
                maxLen = Math.max(maxLen, pref[i - 1] + 1);
            }
            if (i < n - 1) {
                // Extend the subarray starting at i + 1
                maxLen = Math.max(maxLen, suff[i + 1] + 1);
            }
            if (i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1]) {
                // Bridge left and right subarrays
                maxLen = Math.max(maxLen, pref[i - 1] + 1 + suff[i + 1]);
            }
        }

        return maxLen;
    }
}