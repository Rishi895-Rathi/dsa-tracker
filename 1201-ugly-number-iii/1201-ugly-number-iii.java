class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long left = 1;
        long right = (long)n * Math.min(a, Math.min(b, c));
        long lcmAB = lcm(a, b);
        long lcmBC = lcm(b, c);
        long lcmAC = lcm(a, c);
        long lcmABC = lcm(lcmAB, c);
        while(left < right){
            long mid = left + (right - left) / 2;
            long count = mid/a + mid/b + mid/c - mid/lcmAB - mid/lcmBC - mid/lcmAC + mid/lcmABC;
            if(count >= n){
                right = mid;
            }
            else{
                left = mid + 1;
            }
        }
        return (int)left;
    }
    public long gcd(long a, long b){
        if(b == 0) return a;
        return gcd(b, a % b);
    }
    public long lcm(long a, long b){
        return (a / gcd(a, b)) * b;
    }
}