class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        
        // Calculate the total sum using long to prevent integer overflow
        for (int num : nums) {
            totalSum += num;
        }
        
        long prefixSum = 0;
        long minDiff = Long.MAX_VALUE;
        int resultIndex = 0;
        
        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];
            
            // Average of the first i + 1 elements
            long leftAvg = prefixSum / (i + 1);
            
            // Average of the remaining n - i - 1 elements (0 if none remain)
            long rightAvg = (i == n - 1) ? 0 : (totalSum - prefixSum) / (n - i - 1);
            
            long diff = Math.abs(leftAvg - rightAvg);
            
            if (diff < minDiff) {
                minDiff = diff;
                resultIndex = i;
            }
        }
        
        return resultIndex;
    }
}