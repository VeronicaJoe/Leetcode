class Solution {
    //Perform DFS:
    //           1. Mark all the boundary 0's -> 1 and go along the adj as well and do the same
    //           2. Traverse through the matrix and if 0 -> cnt++ and perform DFS
    public int closedIsland(int[][] grid) 
    {
        int n = grid.length, m = grid[0].length;
        //1. Mark all the boundary 0's -> 1 and go along the adj as well and do the same
        //1st row and last row
        for(int j=0;j<m;j++)
        {
            //1st row
            if(grid[0][j]==0)
            dfs(0,j,grid);
            //last row
            if(grid[n-1][j]==0)
            dfs(n-1,j,grid);
        }
        //1st col and last col
        for(int i=0;i<n;i++)
        {
            //1st col
            if(grid[i][0]==0)
            dfs(i,0,grid);
            //last col
            if(grid[i][m-1]==0)
            dfs(i,m-1,grid);
        }

        // 2. Traverse through the matrix and if 0 -> cnt++ and perform DFS
        int islands = 0;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(grid[i][j]==0)
                {
                    islands++;
                    dfs(i,j,grid);
                }
            }
        }
        return islands;
    }
    private void dfs(int row,int col,int[][] grid)
    {
        //Edge Case 1: Invalid Cells
        if(row<0||col<0||row>=grid.length||col>=grid[0].length)
        return;

        //Edge Case 2: Water Cell
        if(grid[row][col]==1)
        return;

        grid[row][col]=1;//mark as visited

        //UP, DOWN, LEFT, RIGHT
        dfs(row-1,col,grid);
        dfs(row+1,col,grid);
        dfs(row,col-1,grid);
        dfs(row,col+1,grid);
    }
}
