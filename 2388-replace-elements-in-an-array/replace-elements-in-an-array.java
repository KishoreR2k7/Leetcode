class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            if(map.containsKey(operations[i][0])){
                nums[map.get(operations[i][0])]=operations[i][1];
                int oldval=operations[i][0];
                int newval=operations[i][1];
                int index=map.get(oldval);
                map.remove(oldval);
                map.put(newval,index);
            }
        }
        return nums;
    }
}