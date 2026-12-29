class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        List<Integer>[] adj = new ArrayList[n];
        for(int i = 0; i < n; i++){
            adj[i] = new ArrayList<>();
        }
        int[] indegree = new int[n];
        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            adj[u].add(v);
            indegree[v]++;
        }
        int[] memo = new int[1 << n];
        Arrays.fill(memo, -1);
        return solve(0, indegree, n, score, memo, adj);
    }

    private int solve(int mask, int[] indegree, int n, int[] score, int[] memo, List<Integer>[] adj){
        if(mask == (1 << n) - 1) return 0;
        if(memo[mask] != -1) return memo[mask];
        int pos = Integer.bitCount(mask) + 1;
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++){
            if((mask & (1 << i)) != 0) continue; // use for to check the ith bit is set or not 
            if(indegree[i] != 0) continue;
            for(int child : adj[i]){
                indegree[child]--;
            }
            max = Math.max(max, score[i] * pos + solve(mask | (1 << i), indegree, n, score, memo, adj));
            for(int child : adj[i]){
                indegree[child]++;
            }
        }
        return memo[mask] = max;
    }
}