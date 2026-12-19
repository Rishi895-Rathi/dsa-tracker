class Solution {
    public long countPairs(int[] nums, int d) {
        for(int i = 0; i < nums.length; i++){
            nums[i] = digitSum(nums[i]);
        }
        HashMap<Integer, Integer> map = new HashMap<>();
        long ans = 0;
        for(int j = d; j < nums.length; j++){
            map.put(nums[j-d], map.getOrDefault(nums[j-d], 0) + 1);
            ans += map.getOrDefault(nums[j], 0);
        }
        return ans;

    }
    public int digitSum(int num){
        int sum = 0;
        while(num > 0){
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }
}