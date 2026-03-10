public class MinimumFallingPath{
public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int[][] dp = new int[n][n];

        // First row initialization
        for(int j = 0; j < n; j++) {
            dp[0][j] = matrix[0][j];
        }

        // Fill dp table
        for(int i = 1; i < n; i++) {
            for(int j = 0; j < n; j++) {

                int up = dp[i-1][j];

                int leftDiagonal = (j > 0) ? dp[i-1][j-1] : Integer.MAX_VALUE;
                int rightDiagonal = (j < n-1) ? dp[i-1][j+1] : Integer.MAX_VALUE;

                dp[i][j] = matrix[i][j] + Math.min(up, Math.min(leftDiagonal, rightDiagonal));
            }
        }

        // Find minimum in last row
        int min = Integer.MAX_VALUE;

        for(int j = 0; j < n; j++) {
            min = Math.min(min, dp[n-1][j]);
        }

        return min;
    } 
    
}
