class Solution {
    public String replaceDigits(String s) {
        StringBuilder res = new StringBuilder();
        for(int i = 1; i < s.length(); i += 2){
            res.append(s.charAt(i - 1));
            int val = s.charAt(i) - '0';
            char c = (char)(s.charAt(i - 1) + val);
            res.append(c);
        }
        if(s.length() % 2 != 0){
            res.append(s.charAt(s.length() - 1));
        }
        return res.toString();
    }
}