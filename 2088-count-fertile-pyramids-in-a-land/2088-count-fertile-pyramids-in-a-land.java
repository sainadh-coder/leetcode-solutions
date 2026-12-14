class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] up = new int[m][n];
        int[][] down = new int[m][n];
        int ans = 0;
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    int left = (r + 1 < m && c - 1 >= 0) ? up[r + 1][c - 1] : 0;
                    int mid = (r + 1 < m) ? up[r + 1][c] : 0;
                    int right = (r + 1 < m && c + 1 < n) ? up[r + 1][c + 1] : 0;
                    up[r][c] = 1 + Math.min(left, Math.min(mid, right));
                    ans += up[r][c] - 1;
                }
            }
        }
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    int left = (r - 1 >= 0 && c - 1 >= 0) ? down[r - 1][c - 1] : 0;
                    int mid = (r - 1 >= 0) ? down[r - 1][c] : 0;
                    int right = (r - 1 >= 0 && c + 1 < n) ? down[r - 1][c + 1] : 0;
                    down[r][c] = 1 + Math.min(left, Math.min(mid, right));
                    ans += down[r][c] - 1;
                }
            }
        }
        return ans;
    }
}