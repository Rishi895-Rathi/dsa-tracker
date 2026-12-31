class Solution {
    public int maxRotateFunction(int[] nums) {
        int n = nums.length;
        long sum = 0 , curr = 0, max;
        for(int i = 0; i < n; i++){
            sum += nums[i];
            curr += i * nums[i];
        }
        max = curr;
        for(int i = n - 1; i > 0; i--){
            curr = curr + sum - n * nums[i];
            max = Math.max(max, curr);
        }
        return (int)max;
    }
}