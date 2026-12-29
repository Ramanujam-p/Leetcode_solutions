class Solution {
    public boolean checkXMatrix(int[][] grid) {
        int n=grid.length;
        boolean f=true;
        for(int i=0;i<n;i++)
            if(grid[i][i]==0 ||grid[i][n-1-i]==0)
                f=false;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(i==j||i==n-1-j) continue;
                if(grid[i][j]!=0) f=false;
            }
        }
        return f;
    }
}