import java.util.*;
class Solution {
    public int minDeletion(String s, int k) {
        Hashtable<Character, Integer> map = new Hashtable<>();
        int ans = 0;
        for(char c : s.toCharArray()){
            map.put(c , map.getOrDefault(c , 0)+1);
        }
        int rem = map.size() - k;
        List<Integer> fre = new ArrayList<>(map.values());
        Collections.sort(fre);
        for(int i = 0; i < rem; i++){
            ans += fre.get(i);
        }
        return ans;
    }
}