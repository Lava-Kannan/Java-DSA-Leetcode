class Solution {
    public int minDistance(String word1, String word2) {
        int r = word1.length();
        int c = word2.length();
        int dp[][] = new int [r+1][c+1];
        for(int i=1;i<=r;i++){
            dp[i][0]=i;
        }
        for(int j=1;j<=c;j++){
            dp[0][j]=j;
        }
        for(int i=1;i<=r;i++){
            for(int j=1;j<=c;j++){
                if(word1.charAt(i-1)==word2.charAt(j-1)){
                    dp[i][j]=dp[i-1][j-1];
                }
                else{
                    dp[i][j] =1+ Math.min(dp[i][j-1],dp[i-1][j]);
                }
            }
        }
        return dp[r][c];
    }
}