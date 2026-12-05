class Solution {
    public int firstMatchingIndex(String s) {
        int i = 0; int j= s.length();
        while(i<j){
            if(s.charAt(i)==s.charAt(j-1)){
                return i;
            }
            i++ ; j--;
        }
        return -1;
    }
}