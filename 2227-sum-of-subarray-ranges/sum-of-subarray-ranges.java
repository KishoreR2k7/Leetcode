class Solution {
    public long subArrayRanges(int[] nums) {
        long sum=0;
        for(int i=0;i<nums.length;i++){
            int min=nums[i],max=nums[i];
            for(int j=i+1;j<nums.length;j++){
                max=Math.max(nums[j],max);
                min=Math.min(nums[j],min);
                sum+=(max-min);
            }
        }
        return sum;
    }
}