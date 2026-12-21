class Solution {
    HashSet<String> set = new HashSet<>();
    public boolean possiblyEquals(String s1, String s2) {
        return dfs(s1, s2, 0, 0, 0);
    }
    public boolean dfs(String s1, String s2, int i, int j, int diff){
        int n = s1.length();
        int m = s2.length();
        if(i == n && j == m){
            return diff == 0;
        }
        String key = i + "," + j + "," + diff;
        if(set.contains(key)) return false;
        // s1 has extra unmatched characters
        if(diff > 0 && j < m && Character.isLetter(s2.charAt(j))){
            if(dfs(s1, s2, i, j+1, diff-1)) return true;
        }
        // s2 has extra unmatched characters
        if(diff < 0 && i < n && Character.isLetter(s1.charAt(i))){
            if(dfs(s1, s2, i+1, j, diff+1)) return true;
        }
        // Both sides are balanced
        if(diff == 0 && i < n && j < m && Character.isLetter(s1.charAt(i)) && Character.isLetter(s2.charAt(j))){
            if(s1.charAt(i) == s2.charAt(j)) {
                if(dfs(s1, s2, i+1, j+1, 0)) return true;
            }
        }
        // Parse numbers from s1
        if(diff <= 0 && i < n && Character.isDigit(s1.charAt(i))){
            int num = 0;
            for(int k = i; k < n && k < i+3 && Character.isDigit(s1.charAt(k)); k++){
                num = num * 10 + (s1.charAt(k) - '0');
                if(dfs(s1, s2, k+1, j, diff+num)) return true;
            }
        }
        // Parse numbers from s2
        if(diff >= 0 && j < m && Character.isDigit(s2.charAt(j))){
            int num = 0;
            for(int k = j; k < m && k < j+3 && Character.isDigit(s2.charAt(k)); k++){
                num = num * 10 + (s2.charAt(k) - '0');
                if(dfs(s1, s2, i, k+1, diff-num)) return true;
            }
        }
        set.add(key);
        return false;
    }
}