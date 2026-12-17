class Solution {
    public boolean canWinNim(int n) {

        if(n % 4 == 0) return false;
        return true;
    }
}

// class Solution {
//     public boolean canWinNim(int n){
//         int i = 0;
//         while(n > 3){
//             n -= 3;
//             i++;
//         }
//         return i % 2 == 0;
//     }
// }