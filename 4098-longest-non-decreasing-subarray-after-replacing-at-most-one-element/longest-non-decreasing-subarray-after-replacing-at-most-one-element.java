class Solution {
    public int longestSubarray(int[] nums) {
        int cindex = 0, max = 1, mindex = -1, originalval = 0;
        boolean raised = false;
        if (nums.length == 1) {
            return 1;
        }
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] <= nums[i + 1]) {
                max = Math.max(max, i - cindex + 2);
            } else {
                if (mindex >= cindex) {
                    nums[mindex] = originalval;
                    cindex = raised ? mindex - 1 : mindex + 1;
                    i = cindex - 1;
                    originalval = 0;
                    mindex = -1;
                    raised = false;
                    continue;
                }
                if (i == cindex || nums[i - 1] <= nums[i + 1]) {
                    originalval = nums[i];
                    nums[i] = nums[i + 1];
                    mindex = i;
                    raised = false;
                } else {
                    originalval = nums[i + 1];
                    nums[i + 1] = nums[i];
                    mindex = i + 1;
                    raised = true;
                }
                max = Math.max(max, i - cindex + 2);
            }
        }
        return max;
    }
}