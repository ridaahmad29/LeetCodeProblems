class Solution {
    public int longestPalindromeSubseq(String s) {
        String t = reverse(s);

        int n = s.length();
        int m = t.length();

        int[][] dp = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                dp[i][j] = -1;
            }
        }
        return lcs(n - 1, m - 1, new StringBuilder(s), new StringBuilder(t), dp);
    }

    static int lcs(int i, int j, StringBuilder s, StringBuilder t, int[][] dp) {
        if (i < 0 || j < 0) {
            return 0;
        }
        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        if (s.charAt(i) == t.charAt(j)) {
            return dp[i][j] = 1 + lcs(i - 1, j - 1, s, t, dp);
        } else {
            return dp[i][j] = Math.max(lcs(i - 1, j, s, t, dp), lcs(i, j - 1, s, t, dp));
        }
    }

    static String reverse(String s) {
        StringBuilder st = new StringBuilder(s);
        s = st.reverse().toString();
        return s;
    }
}