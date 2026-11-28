class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int maxFactor = n;
        int minPrice = Integer.MAX_VALUE;
        int[] freq = new int[maxFactor + 1];

        for(int[] item : items){
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }
        for(int i = 1; i <= maxFactor; i++){
            if(freq[i] > 0){
                for(int j = i * 2; j <= maxFactor; j += i){
                    freq[i] += freq[j];
                }
            }
        }
        Arrays.sort(items, (a, b) -> a[1] - b[1]);
        long ans = 0;
        long rem = budget;

        for(int[] item : items){
            int factor = item[0];
            int price = item[1];
            if(price >= 2L * minPrice) break;
            int gain = freq[factor] - 1;
            if(gain <= 0) continue;
            long take = Math.min(gain, rem / price);
            ans += take * 2;
            rem -= take * price;
        }
        ans += rem / minPrice;
        return (int) ans;
    }
}