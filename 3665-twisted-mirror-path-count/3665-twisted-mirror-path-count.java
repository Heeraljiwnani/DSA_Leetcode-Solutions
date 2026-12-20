
class Solution {

    public int uniquePaths(int[][] grid) {

        int MOD = 1000000007;

        int m = grid.length;
        int n = grid[0].length;

        int[][] right = new int[m][n];
        int[][] down = new int[m][n];

        // Starting position
        right[0][0] = 1;

        // Traverse the grid
        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                // Destination
                if (i == m - 1 && j == n - 1) {
                    continue;
                }

                if (grid[i][j] == 1) {

                    // Mirror cell

                    // Entered from left: reflect down
                    if (i + 1 < m) {

                        down[i + 1][j] =
                            (int)((down[i + 1][j]
                            + (long)right[i][j]) % MOD);
                    }

                    // Entered from above: reflect right
                    if (j + 1 < n) {

                        right[i][j + 1] =
                            (int)((right[i][j + 1]
                            + (long)down[i][j]) % MOD);
                    }

                } else {

                    // Empty cell

                    int total = (int)(
                        ((long)right[i][j] + down[i][j]) % MOD
                    );

                    // Move right
                    if (j + 1 < n) {

                        right[i][j + 1] =
                            (int)((right[i][j + 1]
                            + (long)total) % MOD);
                    }

                    // Move down
                    if (i + 1 < m) {

                        down[i + 1][j] =
                            (int)((down[i + 1][j]
                            + (long)total) % MOD);
                    }
                }
            }
        }

        // Return total valid paths
        return (int)(
            ((long)right[m - 1][n - 1]
            + down[m - 1][n - 1]) % MOD
        );
    }
}
