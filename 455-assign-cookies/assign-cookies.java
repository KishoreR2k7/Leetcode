class Solution {
    public int findContentChildren(int[] g, int[] s) {
        boolean[] dp=new boolean[s.length];
        Arrays.sort(s);
        Arrays.sort(g);
        int count=0,j=0;
        for(int i=0;i<s.length;i++){
            if(j==g.length){
                break;
            }
                if(s[i]>=g[j]){
                    count++;
                    j++;
                }
            }
        return count;
    }
}