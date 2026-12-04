class Solution {
    public int firstMatchingIndex(String s) {
        int i = 0, j = s.length();
        while(i < j){
            if(s.charAt(i) == s.charAt(j - i - 1)){
                return i;
            }
            i++;
        }
        return -1;
    }
}