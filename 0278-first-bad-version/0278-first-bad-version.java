/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int low = 0;
        while(low <= n){
            int m = low + (n - low)/2;
            if(isBadVersion(m)){
                n = m-1;
            }
            else{
                low = m+1;
            }
        }
        return low++;
    }
}