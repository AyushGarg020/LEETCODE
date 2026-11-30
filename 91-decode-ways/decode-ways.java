class Solution {
    public int numDecodings(String s) {
        int n = s.length();
        int[] dp = new int[n+1];

        dp[0] = 1;

        for(int i=1; i<n+1; i++) {
            if(s.charAt(i-1)!='0')
                dp[i] = dp[i-1];

            if(i>1 && s.charAt(i-2)!='0') {
                int twoDigitNumber = Integer.valueOf(s.substring(i-2, i));
                if(twoDigitNumber<=26)
                    dp[i]+=dp[i-2];
            }
        }
        return dp[n];
    }
}
/*class Solution {
    public int numDecodings(String s) {
        Integer[] memo = new Integer[s.length()];
        return dfs(s, 0, memo);
    }

    private int dfs(String s, int i, Integer[] memo) {
        if (i == s.length()) return 1;
        if (memo[i] != null) return memo[i];

        char first = s.charAt(i);
        if (first == '0') {
            memo[i] = 0;
            return 0;
        }

        // 取一位
        int ways = dfs(s, i + 1, memo);

        // 前两位能组成 10 到 26 时，也可以取两位
        if (i + 1 < s.length()) {
            char second = s.charAt(i + 1);
            if (first == '1' || (first == '2' && second <= '6')) {
                ways += dfs(s, i + 2, memo);
            }
        }

        memo[i] = ways;
        return ways;
    }
}*/