class Solution {
    public int[][] generateMatrix(int n) {
        int[][] ret = new int[n][n];
        int left = 0, top = 0;
        int right = n - 1, down = n - 1;
        int count = 1;
        int target = n * n;

        while (count <= target) {
            for (int j = left; j <= right && count <= target; j++) {
                ret[top][j] = count++;
            }
            top++;

            for (int i = top; i <= down && count <= target; i++) {
                ret[i][right] = count++;
            }
            right--;

            for (int j = right; j >= left && count <= target; j--) {
                ret[down][j] = count++;
            }
            down--;

            for (int i = down; i >= top && count <= target; i--) {
                ret[i][left] = count++;
            }
            left++;
        }

        return ret;
    }
}