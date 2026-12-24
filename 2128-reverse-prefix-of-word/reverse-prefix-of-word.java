class Solution {
    public String reversePrefix(String word, char ch) {
        Stack<Character> st=new Stack<>();
        int j=-1;
        for(int i=0;i<word.length();i++){
            st.push(word.charAt(i));
            if(word.charAt(i)==ch){
                j=i;
                break;
            }
        }
        StringBuffer sb=new StringBuffer();
        while(!st.isEmpty()&&j!=-1){
            sb.append(st.pop());
        }
        for(int i=j+1;i<word.length();i++){
            sb.append(word.charAt(i));
        }
        return sb.toString();
    }
}