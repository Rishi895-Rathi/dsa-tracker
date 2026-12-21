// class Solution {
//     public int countDominantElements(int[] nums) {
//         int count = 0;
//         if(nums.length == 1) return 1;
//         for(int i = 0; i < nums.length; i++){
//             if(i == 0 || i == nums.length - 1){
//                 if(i == 0){
//                     if(nums[i] >= nums[i + 1]) count++;
//                 }
//                 if(i == nums.length - 1){
//                     if(nums[i] >= nums[i - 1]) count++;             
//                 }
//             }
//             else{
//                 double avg = (nums[i + 1] + nums[i - 1]) / 2.0;
//                 if(nums[i] >= avg) count++;
//             }
//         }
//         return count;
//     }
// }

class Solution {
    public int countDominantElements(int[] nums) {
        int n = nums.length;
        int cnt = 0;
        if (n == 1){
            return 1;
        }
        if (nums[0] >= nums[1]){
            cnt++;
        }
        for(int i = 1; i < n - 1; i++){
            if(2 * nums[i] >= nums[i-1] + nums[i+1]){
                cnt++;
            }
        }
        if(nums[n-1] >= nums[n-2]){
            cnt++;
        }
        return cnt;
    }
}