class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int level = x;
        while(level < 100){
            if(level < 70){
                if(t < fastRate) break;
                t -= fastRate;
            }
            else{
                if(t < slowRate) break;
                t -= slowRate;
            }
            level++;
        }

        return level;
    }
}