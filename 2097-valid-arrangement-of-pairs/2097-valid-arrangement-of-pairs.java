class Solution {
    public int[][] validArrangement(int[][] pairs) {
        
        HashMap<Integer, List<Integer>> map = new HashMap<>();
        HashMap<Integer, Integer> indegree = new HashMap<>();
        HashMap<Integer, Integer> outdegree = new HashMap<>();
        for(int[] pair : pairs){
            int u = pair[0];
            int v = pair[1];
            map.putIfAbsent(u, new ArrayList<>());
            map.get(u).add(v);
            outdegree.put(u, outdegree.getOrDefault(u, 0) + 1);
            indegree.put(v, indegree.getOrDefault(v, 0) + 1);
        }
        int start = pairs[0][0];
        for(int node : outdegree.keySet()){
            if(outdegree.get(node) - indegree.getOrDefault(node, 0) == 1){
                start = node;
                break;
            }
        }
        Stack<Integer> st = new Stack<>();
        List<Integer> path = new ArrayList<>();
        st.push(start);
        while(!st.isEmpty()){
            int curr = st.peek();
            if(map.containsKey(curr) && !map.get(curr).isEmpty()){
                int next = map.get(curr).remove(map.get(curr).size() - 1);
                st.push(next);
            }
            else{
                path.add(st.pop());
            }
        }
        Collections.reverse(path);
        int[][] ans = new int[pairs.length][2];
        for(int i = 0; i < pairs.length; i++){
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }
}