class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int length = 1, curr = 0;
        for (int i = 1; i < nums.length; i++) {
            curr++;
            if (nums[i] <= nums[i - 1]) {
                length = Math.max(curr, length);
                curr = 0;
            }
        }
        length = Math.max(curr + 1, length);
        return length;
    }
}