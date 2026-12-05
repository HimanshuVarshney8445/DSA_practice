class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(!st.isEmpty()){
                char top = st.peek();
                if(top==ch-1 || top==ch+1 || (top=='a' && ch=='z') || (top=='z' && ch=='a')){
                    st.pop();
                    continue;
                }
            }
            st.push(ch);
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}