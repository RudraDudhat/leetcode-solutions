class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];

        for(int[] e : edges){
            pre[e[1]] = pre[e[1]] | (1 << e[0]);
        }

        int[] dp = new int[1 << n];

        Arrays.fill(dp, -1);
        dp[0] = 0;

        int last = 1 << n;

        for(int mask=0;mask<last;mask++){
            if(dp[mask] == -1) continue;
            int pos = Integer.bitCount(mask) + 1;

            for(int i=0;i<n;i++){
                if((mask & (1 << i)) != 0) continue;
                if((mask & pre[i]) != pre[i]) continue;

                int next = mask | (1 << i);
                dp[next] = Math.max(dp[next], dp[mask] + score[i]*pos);
            }
        }

        return dp[last-1];
    }
}