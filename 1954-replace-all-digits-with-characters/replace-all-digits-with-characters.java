class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder(s);
        for(int i=1;i<s.length();i++){
            if(i%2!=0&&(sb.charAt(i)>='0'&&sb.charAt(i)<='9')){
                sb.setCharAt(i,(char)((sb.charAt(i-1))+(sb.charAt(i)-'0')));
            }
        }
        return sb.toString();
}
}