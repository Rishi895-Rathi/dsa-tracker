class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int temp = 0;
        for(String word : words){
            if(!s.startsWith(word, temp)){
                return false;
            }
            temp += word.length();
            if(temp == s.length()){
                return true;
            }
        }

        return false;
    }
}