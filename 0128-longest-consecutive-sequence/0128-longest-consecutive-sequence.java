class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        Map<Integer, Integer> map = new HashMap<>();
        for(int num : nums){
            set.add(num);
        }
        int n = set.size();
        parent = new int[n];
        size = new int[n];
        int idx = 0;
        for(int num : set){
            map.put(num, idx);
            parent[idx] = idx;
            size[idx] = 1;
            idx++;
        }
        for(int num : set){
            if(set.contains(num + 1)){
                union(map.get(num), map.get(num + 1));
            }
        }
        int ans = 0;
        for(int i = 0; i < n; i++){
            if(parent[i] == i){
                ans = Math.max(ans, size[i]);
            }
        }
        return ans;
    }
    int[] parent;
    int[] size;
    int find(int x){
        if(parent[x] != x){
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    void union(int x, int y){
        int px = find(x);
        int py = find(y);

        if(px == py) return;

        if(size[px] < size[py]){
            parent[px] = py;
            size[py] += size[px];
        }else{
            parent[py] = px;
            size[px] += size[py];
        }
    }
}