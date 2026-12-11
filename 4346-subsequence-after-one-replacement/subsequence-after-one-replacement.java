import java.util.Arrays;

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        if (n > m) {
            return false;
        }

        // pre[i] stores the minimum index in t needed to match s[0...i-1]
        int[] pre = new int[n + 1];
        Arrays.fill(pre, m + 1);
        pre[0] = -1;

        int j = 0;
        for (int i = 0; i < n && j < m; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < m) {
                pre[i + 1] = j;
                j++;
            }
        }

        // suf[i] stores the maximum starting index in t needed to match s[i...n-1]
        int[] suf = new int[n + 1];
        Arrays.fill(suf, -1);
        suf[n] = m;

        j = m - 1;
        for (int i = n - 1; i >= 0 && j >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                suf[i] = j;
                j--;
            }
        }

        // Check if replacing s[i] leaves at least 1 character gap in t between pre[i] and suf[i + 1]
        for (int i = 0; i < n; i++) {
            if (pre[i] < suf[i + 1] - 1) {
                return true;
            }
        }

        return false;
    }
}