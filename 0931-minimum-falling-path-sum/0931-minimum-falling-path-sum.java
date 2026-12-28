class Solution {
    public int minFallingPathSum(int[][] matrix) {
        
        int m = matrix.length;
        int n = matrix[0].length;

        for (int i = 1; i < m; i++) {
            for (int j = 0; j < n; j++) {

                int left = Integer.MAX_VALUE;
                int right = Integer.MAX_VALUE;

                if (j > 0) left = matrix[i - 1][j - 1];
                int top = matrix[i - 1][j];
                if (j < n - 1) right = matrix[i - 1][j + 1];

                matrix[i][j] = matrix[i][j] + 
                                Math.min(left, Math.min(top, right));

            }
        }

        int min = matrix[m - 1][0];
        for (int i = 1; i < n; i++) {
            min = Math.min(min, matrix[m - 1][i]);
        }

        return min;
    }
}