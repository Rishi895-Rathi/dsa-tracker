class Solution {
    public int minimumIndex(int[] capacity, int itemSize) {
        int diff = Integer.MAX_VALUE;
        int ind = -1;
        for(int i = 0; i < capacity.length; i++){
            if(capacity[i] - itemSize >= 0 && capacity[i] < diff){
                diff = capacity[i];
                ind = i;
            }
        }
        return ind;
    }
}