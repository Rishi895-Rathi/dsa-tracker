class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        int len1 = word1.length , len2 = word2.length;
        int i = 0 , j = 0;
        StringBuilder temp1 = new StringBuilder();
        StringBuilder temp2 = new StringBuilder();
        while(i < len1 || j < len2){
            if(i < len1){
                temp1.append(word1[i]);
                i++;
            }if(j < len2){
                temp2.append(word2[j]);
                j++;
            }
        }
        if(temp1.length() != temp2.length()) return false;
        String temp = temp1.toString();
        String t = temp2.toString();
        return temp.contains(t);
    }
}