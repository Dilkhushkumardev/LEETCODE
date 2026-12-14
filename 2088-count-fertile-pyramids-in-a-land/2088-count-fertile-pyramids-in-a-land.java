class Solution {
    public int countPyramids(int[][] grid) {
       return count(grid, false) + count(grid,true); 
    }

    private int count(int[][] grid, boolean inverse){
        int m = grid.length;
        int n = grid[0].length;
        int[] dp = new int[n + 2];
        int total = 0;

        int start = inverse ? 0 : m -1;
        int end = inverse ? m : -1;
        int step = inverse ? 1 : -1;

        for(int i = start; i != end; i += step){
            int[] nextDp = new int[n + 2];
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 1){
                    if(dp[j + 1] > 0){
                        nextDp[j + 1] = 1 + Math.min(dp[j], dp[j + 2]);
                    }else{
                        nextDp[j + 1] = 1;
                    }
                    total += nextDp[j + 1] - 1;
                }
            }
            dp = nextDp;
        }
        return total;
    }
}