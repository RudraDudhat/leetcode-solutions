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

        int cnt = 0;
        int curr = 0;
        int currBulb = -1;

        for(int i=0;i<n;i++){
            curr += vis[i];

            if(curr==0 && currBulb < i){
                cnt++;
                currBulb = i+2;
            }
        }

        return cnt;
    }
}