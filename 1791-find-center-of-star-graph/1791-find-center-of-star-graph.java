class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length+1;

        int[] cnt = new int[n+1];

        for(int[] e : edges){
            cnt[e[0]]++;
            cnt[e[1]]++;
        }

        for(int i=1;i<=n;i++){
            if(cnt[i] == n-1) return i;
        }

        return -1;
    }
}