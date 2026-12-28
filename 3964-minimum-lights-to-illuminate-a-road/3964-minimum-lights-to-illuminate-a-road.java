class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        // boolean[] visible = new boolean[n];
        // for(int i = 0; i < n; i++){
        //     if(lights[i] > 0){
        //         int start = Math.max(0, i - lights[i]);
        //         int end = Math.min(n - 1, i + lights[i]);
        //         for(int j = start; j <= end; j++){
        //             visible[j] = true;
        //         }
        //     }
        // }
        // int ans = 0;
        // for(int i = 0; i < n; i++){
        //     if(!visible[i]){
        //         ans++;
        //         for(int j = i; j <= Math.min(n - 1, i + 2); j++){
        //             visible[j] = true;
        //         }
        //         i += 2;
        //     }
        // }
        // return ans;


        // approach two

        // int[] diff = new int[n + 1];
        // for(int i = 0; i < n; i++){
        //     if(lights[i] > 0){
        //         int l = Math.max(0, i - lights[i]);
        //         int r = Math.min(n - 1, i + lights[i]);
        //         diff[l]++;
        //         diff[r + 1]--;
        //     }
        // }
        // int ans = 0, cover = 0;
        // for(int i = 0; i < n; i++){
        //     cover += diff[i];
        //     if(cover == 0){
        //         ans++;
        //         cover = 1;
        //         if(i + 1 < n) diff[i + 1]++;
        //         if(i + 2 < n) diff[i + 3]--;
        //         i += 2;
        //     }
        // }

        // approach three
        
        int[] diff = new int[n + 1];
        for(int i = 0; i < n; i++){
            if(lights[i] > 0){
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);
                diff[l]++;
                diff[r + 1]--;
            }
        }
        int ans = 0, cover = 0;
        for(int i = 0; i < n; i++){
            cover += diff[i];
            if(cover == 0){
                ans++;
                int pos = Math.min(n - 1, i + 1);
                int l = Math.max(0, pos - 1);
                int r = Math.min(n - 1, pos + 1);

                diff[l]++;
                diff[r + 1]--;

                cover++;
            }
        }
        return ans;
   
    }
}