// class Solution {
//     public int[][] findFarmland(int[][] land) {
//         int m = land.length;
//         int n = land[0].length;
//         boolean[][] visited = new boolean[m][n];
//         List<int[]> list = new ArrayList<>();
//         int[][] dir = {{0,1}, {1,0}};
//         for(int i = 0; i < m; i++){
//             for(int j = 0; j < n; j++){
//                 if(land[i][j] == 1 && !visited[i][j]){
//                     Queue<int[]> q = new LinkedList<>();
//                     q.add(new int[]{i,j});
//                     visited[i][j] = true;
//                     int r2 = i;
//                     int c2 = j;
//                     while(!q.isEmpty()){
//                         int[] curr = q.poll();
//                         r2 = Math.max(r2, curr[0]);
//                         c2 = Math.max(c2, curr[1]);
//                         for(int[] d : dir){
//                             int nr = curr[0] + d[0];
//                             int nc = curr[1] + d[1];
//                             if(nr >= 0 && nr < m && nc >= 0 && nc < n && land[nr][nc] == 1 && !visited[nr][nc]){

//                                 visited[nr][nc] = true;
//                                 q.add(new int[]{nr,nc});
//                             }
//                         }
//                     }
//                     list.add(new int[]{i, j, r2, c2});
//                 }
//             }
//         }
//         return list.toArray(new int[list.size()][]);
//     }
// }

// Approach two


class Solution {
    public static int[] dfs(int[][] land, int row, int col){
        int mr = row;
        int mc = col;
        for(int i = row; i < land.length; i++){
            if(land[i][col] != 1){
                break;
            }
            mr = i;
        }
        for(int j = col; j < land[0].length; j++){
            if(land[row][j] != 1){
                break;
            }
            mc = j;
        }
        for(int i = row; i <= mr; i++){
            for(int j = col; j <= mc; j++){
                land[i][j] = 0;
            }
        }
        return new int[]{row, col, mr, mc};
    }

    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> ans = new ArrayList<>();
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(land[i][j] == 1){
                    int[] temp = dfs(land, i, j);
                    ans.add(temp);
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}