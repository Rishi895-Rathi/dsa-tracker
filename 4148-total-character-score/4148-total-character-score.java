class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int score = 0;
        for(int i = 0; i < word.length(); i++){
            char ch = word.charAt(i);
            int idx = chars.indexOf(ch);
            if(idx != -1 && limits[idx] > 0){
                score++;
                limits[idx]--;
            }
        }

        return score;
    }
}