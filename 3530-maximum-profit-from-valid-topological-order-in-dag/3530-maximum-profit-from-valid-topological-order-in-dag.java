class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prereq[v] |= (1 << u);
        }

        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];

        java.util.Arrays.fill(dp, Integer.MIN_VALUE);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == Integer.MIN_VALUE) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int node = 0; node < n; node++) {
                if ((mask & (1 << node)) != 0) {
                    continue;
                }

                // All prerequisites must already be processed
                if ((prereq[node] & mask) == prereq[node]) {
                    int nextMask = mask | (1 << node);

                    int profit = dp[mask] + score[node] * position;

                    dp[nextMask] = Math.max(dp[nextMask], profit);
                }
            }
        }

        return dp[totalMasks - 1];
    }
}