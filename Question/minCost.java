package Question;

// Path With Minimum Effort  : Only allow left & down
public class minCost {
    public static void main(String[] args) {
        int[][] grid = {
            {31, 100, 65, 12, 18},
            {10, 13, 47, 157, 6},
            {100, 113, 174, 11, 33},
            {88, 124, 41, 20, 140},
            {99, 32, 111, 41, 20}
        };

        int n = grid.length;
        int m = grid[0].length;

        int dp[][] = new int[n][m];
        dp[0][0] = grid[0][0];

        // go from left to right (0,0) -> (0,1)
        for(int j=1; j<m; j++) {
            dp[0][j] = dp[0][j-1] + grid[0][j];
        }

        // go from top to bottom (0,0) -> (1,0)
        for(int i=1; i<n; i++) {
            dp[i][0] = dp[i-1][0] + grid[i][0];
        }

        //Fill rest
        for(int i=1; i<n; i++) {
            for(int j=1; j<m; j++) {
                dp[i][j] = grid[i][j] + Math.min(dp[i-1][j], dp[i][j-1]);
            }
        }

        System.out.println("Minimum cost path is : " + dp[n-1][m-1]);
    }
    
}
