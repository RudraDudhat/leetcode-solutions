class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] vis = new int[n+1];

        for(int i=0;i<n;i++){
            if(lights[i]==0) continue;
            int min = Math.max(0, i-lights[i]);
            int max = Math.min(n-1, i+lights[i]);

            vis[min]++;
            vis[max+1]--;
        }

        for(int i=1;i<n+1;i++){
            vis[i] += vis[i-1];
        }

        int cnt = 0;

        for(int i=0;i<n;i++){
            if(vis[i]>=1) continue;

            cnt++;
            i += 2;
        }

        return cnt;
    }
}