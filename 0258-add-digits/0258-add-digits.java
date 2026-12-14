class Solution {
    public int addDigits(int num) {

        // approach one : brute force approach 
        // while(num >= 10){
        //     int sum = 0;
        //     while(num > 0){
        //         sum += num % 10;
        //         num /= 10;
        //     }
        //     num = sum;
        // }

        //  approach two : Digital root 

        //Why % 9? A number and the sum of its digits have the same remainder when divided by 9. So % 9 gives us the final digit directly.
        
        //Why -1 and +1? Because multiples of 9 have remainder 0, but their digital root should be 9. Subtracting 1 before modulo and adding 1 afterward handles this case.
        
        if(num == 0) return 0;
        return 1 + (num - 1) % 9;
    }
}