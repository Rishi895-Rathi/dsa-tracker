class Solution {
    public int secondHighest(String s) {

        int max2 = -1;
        int max1 = -1;
        for(int i = 0; i < s.length(); i++){
            if(Character.isDigit(s.charAt(i))){
                int dig = s.charAt(i) - '0';
                if(dig > max1){
                    max2 = max1;
                    max1 = dig;
                }
                if(dig > max2 && dig < max1){
                    max2 = dig;
                }
            }
            else{
                continue;
            }
        }
        return max2; 
    }
}