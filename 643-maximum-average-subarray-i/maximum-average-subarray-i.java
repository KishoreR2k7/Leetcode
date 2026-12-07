class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double sum=0,max=Double.NEGATIVE_INFINITY;
        if(nums.length==1){
            return (double) nums[0];
        }
        for(int i=0;i<nums.length;i++){
            if(i>=k){
                sum=(double)(sum-nums[i-k]);
                sum+=(double)nums[i];
                max=Math.max(max,(sum/k));
            }
            if(i<k){
                sum+=(double)nums[i];
            }
            if(i==k-1){
                max=Math.max(max,(sum/k));
            }
        }
        return max;
    }
}