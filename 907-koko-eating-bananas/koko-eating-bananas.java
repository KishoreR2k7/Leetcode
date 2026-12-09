class Solution {
    public static boolean isvalid(int[] arr,int h,long min){
        long count=0;
        for(int i=0;i<arr.length;i++){
            long curr=arr[i];
            count+=(long)((curr+(min-1))/min);
        }
        return count>h?false:true;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int max=0,min=1;
        if(piles.length==1){
            long curr=piles[0];
            int count=0;
            while(curr>h){
                count++;
                curr-=h;
            }
            if(curr<=h){
                count++;
            }
            return count;
        }
        for(int i=0;i<piles.length;i++){
            max=Math.max(piles[i],max);
        }
        int ans=0;
        while(min<=max){
            int mid=(max+min)/2;
            if(isvalid(piles,h,mid)){
                ans=mid;
                max=mid-1;
            }else{
                min=mid+1;
            }
        }
        return ans;
    }
}