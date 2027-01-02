class Solution {
    public int nthUglyNumber(int n) {
        int[] ugly = new int[n];
        ugly[0] = 1;
        int p2 = 0, p3 = 0, p5 = 0;
        for(int i = 1; i < n; i++){
            int a = ugly[p2] * 2;
            int b = ugly[p3] * 3;
            int c = ugly[p5] * 5;
            int next = Math.min(a, Math.min(b, c));
            ugly[i] = next;
            if(next == a) p2++;
            if(next == b) p3++;
            if(next == c) p5++;
        }
        return ugly[n - 1];
    }
}