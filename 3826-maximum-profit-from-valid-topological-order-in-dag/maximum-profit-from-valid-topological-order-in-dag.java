import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        // pre[v] stores a bitmask of all nodes u that must appear before v
        int[] pre = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            pre[v] |= (1 << u);
        }

        int totalStates = 1 << n;
        int[] dp = new int[totalStates];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalStates; mask++) {
            if (dp[mask] == -1) {
                continue;
            }

            // Next node placed gets this 1-based multiplier
            int pos = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {
                // Skip if node v is already included in mask
                if ((mask & (1 << v)) != 0) {
                    continue;
                }

                // Check if all prerequisite nodes of v are already processed
                if ((mask & pre[v]) == pre[v]) {
                    int nextMask = mask | (1 << v);
                    dp[nextMask] = Math.max(dp[nextMask], dp[mask] + pos * score[v]);
                }
            }
        }

        return dp[totalStates - 1];
    }
}