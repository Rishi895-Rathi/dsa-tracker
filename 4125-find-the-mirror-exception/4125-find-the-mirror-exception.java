class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }
        for(int num : nums){
            int temp = num;
            int rev = 0;
            while(temp > 0){
                rev = rev * 10 + temp % 10;
                temp /= 10;
            }
            if(!set.contains(rev)){
                return num;
            }
        }
        return -1;
    }
}