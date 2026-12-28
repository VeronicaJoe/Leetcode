class Solution {
    //Perform DFS:
    //           1. '1'-unvisited and increment cnt
    //           2. Perform DFS and get the neighbors and if its a valid cell and '1' keep moving
    //           3. UP(r-1,c) ,DOWN(r+1,c), LEFT(r,c-1), RIGHT(r,c+1)
    public int numIslands1(char[][] grid) 
    {
        int islands = 0;
        int n = grid.length;
        int m = grid[0].length;

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(grid[i][j]=='1')
                {
                    islands++;
                    dfs(i,j,grid);
                }
            }
        }
        return islands;
    }
    private void dfs(int row,int col,char[][] grid)
    {
        //Edge Case 1:
        if(row<0||col<0||row>=grid.length||col>=grid[0].length)
        return;

        //Edge Case 2:
        if(grid[row][col]=='0')
        return;

        //mark as visited 
        grid[row][col]='0';

        //get the neighbors
        dfs(row-1,col,grid);//UP
        dfs(row+1,col,grid);//DOWN
        dfs(row,col-1,grid);//LEFT
        dfs(row,col+1,grid);//RIGHT
    }
    //TC: O(NXM) - 2 loops
    //SC: O(NXM) - Recursion stack

    //Perform BFS:
    //            Get the first '1' and add to queue<row,col> - similar to DFS
    //            Increment the cnt and perform BFS 
    //            While q is not empty:
    //                   Poll() - row,col
    //                   mark as visited - '1'->'0'
    //                   Get the neighbors(UP,DOWN,LEFT,RIGHT) and add to queue 

    public int numIslands(char[][] grid) 
    {
        int islands = 0;
        int n = grid.length,m=grid[0].length;
        Queue<int[]> q = new LinkedList<>();//q<row,col>
        int[][] dirs = {{-1,0},{1,0},{0,-1},{0,1}};  //UP,DOWN,LEFT,RIGHT    
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(grid[i][j]=='1')
                {
                    islands++;
                    grid[i][j]='0';
                    q.offer(new int[]{i,j});
                    while(!q.isEmpty())
                    {
                        int[] curr = q.poll();

                        //4 DIR
                        for(int[] dir:dirs)
                        {
                            int row = curr[0]+dir[0];
                            int col = curr[1]+dir[1];

                            //check if valid cell
                            if(row>=0&&col>=0&&row<grid.length&&col<grid[0].length)
                            {
                                //check if not visited
                                if(grid[row][col]=='1')
                                {
                                    grid[row][col]='0';//mark as visited
                                    q.offer(new int[]{row,col});//add to queue
                                }
                            }
                        }
                    }
                }
            }
        }
        return islands;
    }
}
