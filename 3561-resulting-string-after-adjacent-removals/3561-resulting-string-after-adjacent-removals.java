class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        StringBuilder str = new StringBuilder();

        for(char ch : s.toCharArray()){
            if(!st.isEmpty() && (Math.abs(st.peek() - ch) == 1 || Math.abs(st.peek() - ch) == 25)){
                st.pop();
            }
            else st.push(ch);
        }
        for(char ch: st){
            str.append(ch);
        }
        return str.toString();
    }
}