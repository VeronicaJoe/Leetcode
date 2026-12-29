class Solution {
    public int orangesRotting(int[][] grid) 
    {
        //1. Add all the rotten oranges to the queue   
        //2. Perform BFS:
        //              While the queue is not empty,
        //              For every level (size of queue) get the adjacent fresh oranges
        //              Mark them as rotten(2) and the cells(r,c) to queue
        //              if queue is not empty - increment the mins
        //3. Traverse through the grid again and if any fresh oranges spotted then return -1 else the mins

        int n = grid.length, m = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        int mins = 0,freshCnt = 0;
        int[][] dirs = {{1,0},{0,1},{-1,0},{0,-1}};
        //1. Add all the rotten oranges to the queue 

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(grid[i][j]==2)
                q.offer(new int[]{i,j});
                else if(grid[i][j]==1)
                freshCnt++;
            }
        }

         //2. Perform BFS:
        //              While the queue is not empty,
        //              For every level (size of queue) get the adjacent fresh oranges
        //              Mark them as rotten(2) and add the cells(r,c) to queue
        //              if queue is not empty - increment the mins

        while(!q.isEmpty())
        {
            int size = q.size();
            for(int i=0;i<size;i++)
            {
                int[] curr = q.poll();
                int r = curr[0];
                int c = curr[1];


                //get the adjacent fresh oranges
                for(int[] dir:dirs)
                {
                    int dr = dir[0];
                    int dc = dir[1];
                    int adjRow = dr+r;
                    int adjCol = dc+c;

                    //Edge Case: Valid Cell
                    if(adjRow>=0&&adjCol>=0&&adjRow<grid.length&&adjCol<grid[0].length)
                    {
                        //Edge Case: Fresh Orange
                        if(grid[adjRow][adjCol]==1)
                        {
                            // Mark them as rotten(2)
                            grid[adjRow][adjCol]=2;
                            freshCnt--;
                            // Add the cells(r,c) to queue
                            q.offer(new int[]{adjRow,adjCol});
                        }
                    }
                }
            }
            if(!q.isEmpty())
            mins++;
        }

         //3. Traverse through the grid again and if any fresh oranges spotted then return -1 else the mins

        // for(int i=0;i<n;i++)
        // {
        //     for(int j=0;j<m;j++)
        //     {
        //         if(grid[i][j]==1)
        //         return -1;
        //     }
        // }

        return freshCnt==0?mins:-1;
    }
}
