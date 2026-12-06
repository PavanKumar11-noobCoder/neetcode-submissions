class Solution {
    public int minDistance(String word1, String word2) {
        int len1 = word1.length(), len2 = word2.length();
        int[][] dp = new int[len1 + 1][len2 + 1];
        editDistance(dp, word1, word2, len1, len2);
        return dp[len1][len2];
    }

    int editDistance(int[][] dp, String word1, String word2, int i, int j) {
        if (i == 0) {
            return dp[i][j] = j;
        } 
        if (j == 0) {
            return dp[i][j] = i;
        }
        if (dp[i][j] != 0) {
            return dp[i][j];
        }
        if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
            dp[i][j] = editDistance(dp, word1, word2, i - 1, j - 1);
        } else {
            dp[i][j] = 1 + Math.min(
                editDistance(dp, word1, word2, i - 1, j - 1),
                Math.min(editDistance(dp, word1, word2, i, j - 1),
                        editDistance(dp, word1, word2, i - 1, j))
            );
        }
        return dp[i][j];
    }
}
