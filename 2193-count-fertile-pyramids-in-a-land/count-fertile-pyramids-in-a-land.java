class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int ans = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                int height = 1;

                while (true) {
                    int row = i + height;
                    int left = j - height;
                    int right = j + height;

                    if (row >= m || left < 0 || right >= n) {
                        break;
                    }

                    boolean valid = true;

                    for (int k = left; k <= right; k++) {
                        if (grid[i][j] == 0 || grid[row][k] == 0) {
                            valid = false;
                            break;
                        }
                    }

                    if (!valid) break;

                    ans++;
                    height++;
                }
            }
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                int height = 1;

                while (true) {
                    int row = i - height;
                    int left = j - height;
                    int right = j + height;

                    if (row < 0 || left < 0 || right >= n) {
                        break;
                    }

                    boolean valid = true;

                    for (int k = left; k <= right; k++) {
                        if (grid[i][j] == 0 || grid[row][k] == 0) {
                            valid = false;
                            break;
                        }
                    }

                    if (!valid) break;

                    ans++;
                    height++;
                }
            }
        }

        return ans;
    }
}