package pl.edu.pw.ee.aisd2026zex6.lcs;

public class LongestCommonSubsequence {

    public String findLcs(String left, String top) {
        int[][] dp = new int[left.length() + 1][top.length() + 1];

        for (int i = 1; i <= left.length(); i++) {
            for (int j = 1; j <= top.length(); j++) {
                if (left.charAt(i - 1) == top.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        StringBuilder result = new StringBuilder();
        int i = left.length();
        int j = top.length();

        while (i > 0 && j > 0) {
            if (left.charAt(i - 1) == top.charAt(j - 1)) {
                result.append(left.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] >= dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }

        return result.reverse().toString();
    }
}
