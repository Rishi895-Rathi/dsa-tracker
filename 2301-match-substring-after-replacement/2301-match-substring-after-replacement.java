class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        HashMap<Character, HashSet<Character>> map = new HashMap<>();
        for(char[] arr : mappings){
            map.putIfAbsent(arr[0], new HashSet<>());
            map.get(arr[0]).add(arr[1]);
        }
        int n = s.length();
        int m = sub.length();
        for(int i = 0; i <= n - m; i++){
            if(s.charAt(i) != sub.charAt(0) && !map.getOrDefault(sub.charAt(0), new HashSet<>()).contains(s.charAt(i))){
                continue;
            }
            int j = 0;
            while(j < m){
                char a = sub.charAt(j);
                char b = s.charAt(i + j);
                if(a == b || map.getOrDefault(a, new HashSet<>()).contains(b)){
                    j++;
                }else{
                    break;
                }
            }
            if(j == m){
                return true;
            }
        }
        return false;
    }
}