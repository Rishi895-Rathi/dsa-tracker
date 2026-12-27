// 

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] on = new int[101];

        for (Integer bulb : bulbs) {
            on[bulb] ^= bulb;
        }

        List<Integer> ans = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            if (on[i] != 0) {
                ans.add(i);
            }
        }

        return ans;
    }
}