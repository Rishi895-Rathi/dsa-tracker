class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;
        long[] prefix = new long[n];
        long[] suffix = new long[n];
        long min = Long.MAX_VALUE;
        int ans = 0;
        prefix[0] = nums[0];
        suffix[n - 1] = nums[n - 1];

        for(int i = 1; i < n; i++){
            prefix[i] = prefix[i - 1] + nums[i];
            suffix[n - i - 1] = suffix[n - i] + nums[n - i - 1];
        }
        for(int i = 0; i < n; i++){
            long leftAvg = prefix[i] / (i + 1);
            long rightAvg = 0;
            if(i != n - 1){
                rightAvg = suffix[i + 1] / (n - i - 1);
            }
            long diff = Math.abs(leftAvg - rightAvg);
            if(diff < min){
                min = diff;
                ans = i;
            }
        }
        return ans;
    }
}