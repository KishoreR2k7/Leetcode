class Solution {
    public int minimumAverageDifference(int[] nums) {
        HashMap<Integer,Long> map=new HashMap<>();
        long sum=0;
        int j=0;
        for(int num:nums){
            sum+=num;
            map.put(j,sum);
            j++;
        }
        int index=0;
        long prev=Long.MAX_VALUE;
        for(int i=0;i<nums.length-1;i++){
            long left=map.get(i);
            long right=sum-left;
            long diff=Math.abs((left/(i+1))-(right/(nums.length-(i+1))));
            if(diff<prev){
                prev=diff;
                index=i;
            }
        }
        if(prev>sum/nums.length){
            return nums.length-1;
        }
        return index;
    }
}