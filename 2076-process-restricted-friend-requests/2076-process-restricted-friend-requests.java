class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i < n; i++){
            graph.add(new ArrayList<>());
        }
        boolean[] ans = new boolean[requests.length];
        for(int i = 0; i < requests.length; i++){
            int u = requests[i][0];
            int v = requests[i][1];
            Set<Integer> groupU = bfs(graph, u);
            Set<Integer> groupV = bfs(graph, v);
            if(groupU.contains(v)){
                ans[i] = true;
                continue;
            }
            boolean conflict = false;
            for(int[] r : restrictions){
                int a = r[0];
                int b = r[1];
                if((groupU.contains(a) && groupV.contains(b)) ||
                   (groupU.contains(b) && groupV.contains(a))){
                    conflict = true;
                    break;
                }
            }
            if(!conflict){
                graph.get(u).add(v);
                graph.get(v).add(u);
                ans[i] = true;
            }
        }
        return ans;
    }

    public Set<Integer> bfs(List<List<Integer>> graph, int src){
        Set<Integer> set = new HashSet<>();
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(src);
        set.add(src);
        while(!q.isEmpty()){
            int node = q.poll();
            for(int nei : graph.get(node)){
                if(set.add(nei)){
                    q.offer(nei);
                }
            }
        }
        return set;
    }
}