class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for(int i = 0; i < n; i++){
            if(group[i] == -1){
                group[i] = m++;
            }
        }
        HashMap<Integer, List<Integer>> map = new HashMap<>();
        for(int i = 0; i < m; i++){
            map.put(i, new ArrayList<>());
        }
        for(int i = 0; i < n; i++){
            map.get(group[i]).add(i);
        }
        List<Integer>[] groupGraph = new ArrayList[m];
        List<Integer>[] itemGraph = new ArrayList[n];
        for(int i = 0; i < m; i++){
            groupGraph[i] = new ArrayList<>();
        }
        for(int i = 0; i < n; i++){
            itemGraph[i] = new ArrayList<>();
        }
        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];
        for(int i = 0; i < n; i++) {
            for(int prev : beforeItems.get(i)){
                if(group[prev] == group[i]){
                    itemGraph[prev].add(i);
                    itemIndegree[i]++;
                }
                else{
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }
        List<Integer> groups = new ArrayList<>();
        for(int i = 0; i < m; i++){
            groups.add(i);
        }
        List<Integer> sortedGroups = topoSort(groupGraph, groupIndegree, groups);
        if(sortedGroups.size() != m){
            return new int[0];
        }
        List<Integer> ans = new ArrayList<>();
        for(int g : sortedGroups){
            List<Integer> items = map.get(g);
            List<Integer> sortedItems = topoSort(itemGraph, itemIndegree, items);
            if(sortedItems.size() != items.size()){
                return new int[0];
            }
            ans.addAll(sortedItems);
        }
        int[] result = new int[n];
        for(int i = 0; i < n; i++){
            result[i] = ans.get(i);
        }
        return result;
    }
    List<Integer> topoSort(List<Integer>[] graph, int[] indegree, List<Integer> nodes){
        Queue<Integer> q = new LinkedList<>();
        for(int node : nodes){
            if(indegree[node] == 0){
                q.offer(node);
            }
        }
        List<Integer> ans = new ArrayList<>();
        while(!q.isEmpty()){
            int curr = q.poll();
            ans.add(curr);
            for(int next : graph[curr]){
                indegree[next]--;
                if(indegree[next] == 0){
                    q.offer(next);
                }
            }
        }
        return ans;
    }
}