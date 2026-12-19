class Solution {
    public int countPrefixes(String[] words, String s) {
        int count = 0;
        for(String word : words){
            if(s.startsWith(word , 0)){
                count++;
            }
        }
        return count;
    }
}