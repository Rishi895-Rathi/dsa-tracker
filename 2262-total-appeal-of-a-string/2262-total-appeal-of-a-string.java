// Brute Force 

// class Solution {
//     public long appealSum(String s) {
//         int n = s.length();
//         int[][] prefix = new int[n][26];

//         prefix[0][s.charAt(0) - 'a']++;

//         for(int i = 1; i < n; i++){
//             for(int j = 0; j < 26; j++){
//                 prefix[i][j] = prefix[i - 1][j];
//             }

//             prefix[i][s.charAt(i) - 'a']++;
//         }

//         long ans = 0;

//         for(int i = 0; i < n; i++){
//             for(int j = i; j < n; j++){
//                 int count = 0;

//                 for(int c = 0; c < 26; c++){
//                     int freq = prefix[j][c];

//                     if(i > 0){
//                         freq -= prefix[i - 1][c];
//                     }

//                     if(freq > 0){
//                         count++;
//                     }
//                 }

//                 ans += count;
//             }
//         }

//         return ans;
//     }
// }

// workable appraoch 
class Solution {
    public long appealSum(String s) {
        int n = s.length();
        long ans = 0;
        int[] last = new int[26];
        Arrays.fill(last, -1);
        for(int i = 0; i < n; i++){
            int c = s.charAt(i) - 'a';
            ans += (long)(i - last[c]) * (n - i);
            last[c] = i;
        }
        return ans;
    }
}