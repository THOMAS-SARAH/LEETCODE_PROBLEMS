import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> indexByValue = new HashMap<>(nums.length * 2);

        for (int i = 0; i < nums.length; i++) {
            indexByValue.put(nums[i], i);
        }

        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int idx = indexByValue.remove(oldVal);
            nums[idx] = newVal;
            indexByValue.put(newVal, idx);
        }

        return nums;
    }
}