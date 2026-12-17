class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int max = 3 , len = 2;
        for(int i = 2; i < n; i++){
            if(nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]){
                len++;
            }
            else{
                len = 2;
            }
            max = Math.max(max , Math.min(len+1 , n));
        }
        for(int i = 1; i + 1 < n; i++){
            int gap = nums[i + 1] - nums[i - 1];
            if(gap % 2 != 0){
                continue;
            }
            int d = gap / 2;
            if(nums[i] == nums[i - 1] + d){
                continue;
            }
            int left = 1;
            for(int j = i - 1; j >= 1 && nums[j] - nums[j -1] == d; j--){
                left++;
            }
            int right = 1;
            for(int j = i + 1; j + 1 < n && nums[j + 1] - nums[j] == d; j++){
                right++;
            }
            max = Math.max(max , right + left + 1);
        }
        return max;
    }
}