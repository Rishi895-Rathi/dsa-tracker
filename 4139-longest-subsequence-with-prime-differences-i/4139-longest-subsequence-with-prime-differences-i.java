class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int temp = 0 , count = 0;
        while(temp < nums.length){
            count++;
            temp = temp + 2;
        }
        return count;
    }
}