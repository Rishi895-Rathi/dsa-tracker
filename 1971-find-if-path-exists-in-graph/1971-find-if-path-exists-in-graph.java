// class Solution {
//     public boolean validPath(int n, int[][] edges, int source, int destination) {
//         List<List<Integer>> adj = new ArrayList<>();
//         for(int i = 0; i < n; i++){
//             adj.add(new ArrayList<>());
//         }
//         for(int[] e : edges){
//             adj.get(e[0]).add(e[1]);
//             adj.get(e[1]).add(e[0]);
//         }
//         boolean[] visited = new boolean[n];
//         Queue<Integer> q = new LinkedList<>();
//         q.add(source);
//         visited[source] = true;
//         while(!q.isEmpty()){
//             int curr = q.poll();
//             if(curr == destination) return true;
//             for(int nei : adj.get(curr)){
//                 if(!visited[nei]){
//                     visited[nei] = true;
//                     q.add(nei);
//                 }
//             }
//         }
//         return false;
//     }
// }

// Approach two 

class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        int[] parent = new int[n];
        for(int i = 0; i < n; i++) parent[i] = i;
        for(int[] e : edges){
            int a = root(parent, e[0]);
            int b = root(parent, e[1]);
            parent[a] = b;
        }
        return root(parent, source) == root(parent, destination);
    }
    private int root(int[] parent, int node){
        while(node != parent[node]){
            parent[node] = parent[parent[node]];
            node = parent[node];
        }
        return node;
    }
}