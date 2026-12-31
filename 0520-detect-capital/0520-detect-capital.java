class Solution {
    public boolean detectCapitalUse(String word) {
        if(word.length() == 1) return true;

        boolean upper = Character.isUpperCase(word.charAt(1));
        for(int i = 1; i < word.length(); i++){
            if(Character.isUpperCase(word.charAt(i)) != (Character.isUpperCase(word.charAt(0)) && upper)){
                return false;
            }
        }
        return true;
    }
}