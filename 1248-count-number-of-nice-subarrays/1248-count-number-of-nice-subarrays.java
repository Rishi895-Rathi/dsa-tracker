class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int prefixCount = 0;
        int result = 0;
        for(int num : nums){
            if(num % 2 != 0){
                prefixCount++;
            }
            result += map.getOrDefault(prefixCount - k, 0);
            map.put(prefixCount, map.getOrDefault(prefixCount, 0) + 1);
        }
        return result;
    }
}