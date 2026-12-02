class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> st = new Stack<>();
        for(char ch: num.toCharArray()){
            while(!st.isEmpty() && k>0 && st.peek()>ch){
                st.pop();
                k--;
            }
            st.push(ch);
        }
        while(k>0 && !st.isEmpty()){
            st.pop(); k--;
        }
        StringBuilder ans = new StringBuilder();
        for(char ch: st){
            ans.append(ch);
        }
        int i =0;
        while(i< ans.length() && ans.charAt(i)=='0'){
            i++;
        }
        String res = ans.substring(i);
        return res.length()==0 ? "0" : res;
    }
}