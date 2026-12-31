class NumMatrix {
    private int[][] prefixSum;

    public NumMatrix(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        prefixSum = new int[n][m];
        prefixSum[0][0] = matrix[0][0];

        for(int i=1;i<n;i++) prefixSum[i][0] = matrix[i][0]+prefixSum[i-1][0];
        for(int i=1;i<m;i++) prefixSum[0][i] = matrix[0][i]+prefixSum[0][i-1];

        for(int i=1;i<n;i++){
            for(int j=1;j<m;j++){
                prefixSum[i][j] = prefixSum[i][j-1]+prefixSum[i-1][j]-prefixSum[i-1][j-1]+matrix[i][j];

            }
        }
        
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {

        int topRight = (row1>0)? prefixSum[row1-1][col2]:0;
        int bottomLeft = (col1>0) ? prefixSum[row2][col1-1]:0;
        int overlap = (row1>0 && col1>0) ? prefixSum[row1-1][col1-1]:0;
        return prefixSum[row2][col2]-topRight - bottomLeft+overlap;
        
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */