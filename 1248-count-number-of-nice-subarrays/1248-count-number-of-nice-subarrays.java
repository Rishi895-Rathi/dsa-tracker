// class Solution {
//     public int numberOfSubarrays(int[] nums, int k) {
//         HashMap<Integer, Integer> map = new HashMap<>();
//         map.put(0, 1);
//         int prefixCount = 0;
//         int result = 0;
//         for(int num : nums){
//             if(num % 2 != 0){
//                 prefixCount++;
//             }
//             result += map.getOrDefault(prefixCount - k, 0);
//             map.put(prefixCount, map.getOrDefault(prefixCount, 0) + 1);
//         }
//         return result;
//     }
// }

//Approach two
 class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int n = nums.length;
        int[] cnt = new int[n + 1];
        cnt[0] = 1;
        int ans = 0, t = 0;
        for(int v : nums){
            t += v & 1;
            if(t - k >= 0){
                ans += cnt[t - k];
            }
            cnt[t]++;
        }
        return ans;
    }
}