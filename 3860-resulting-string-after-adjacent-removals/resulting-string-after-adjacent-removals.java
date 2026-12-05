class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            if (!st.isEmpty() && (
                Math.abs(st.peek() - curr) == 1 || 
                (st.peek() == 'z' && curr == 'a') || 
                (st.peek() == 'a' && curr == 'z')
            )) {
                st.pop();
            } else {
                st.push(curr);
            }
        } 
        StringBuilder a = new StringBuilder();
        while (!st.isEmpty()) {
            a.append(st.pop());
        }
        return a.reverse().toString();
    }
}