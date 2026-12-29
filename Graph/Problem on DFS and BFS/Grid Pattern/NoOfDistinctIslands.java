class Solution {
    public int distinctIslands(ArrayList<String> grid) {
        if(grid.size()==0)
        return 0;
        // code here
        int n = grid.size();
        int m = grid.get(0).length();
        
        
        //convert given list of str -> char[][]
        char[][] islands = new char[n][m];
        int ind = 0;
        for(String row:grid)
        {
            char[] r = row.toCharArray();
            islands[ind] = r;
            ind++;
            
        }
        
        Set<String> set = new HashSet<>();//consists of only unique shapes(coords)
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(islands[i][j]=='L')
                {
                    StringBuilder sb = new StringBuilder();
                    dfs(i,j,i,j,sb,islands);
                    set.add(sb.toString());
                }
            }
        }
        return set.size();
    }
    private void dfs(int row,int col,int stRow,int stCol,StringBuilder sb,char[][] islands)
    {
        //Edge Case 1: Invalid Cell
        if(row<0||col<0||row>=islands.length||col>=islands[0].length)
        return;
        
        //Edge Case 2: Water Cell
        if(islands[row][col]!='L')
        return;
        
        //mark as visited
        islands[row][col]='W';
        
        //Normalize the row and col and append to sb 
        //Do not add abs - as 2 diff shapes with the abs might have same string 
        int normalizeRow = row-stRow;
        int normalizeCol = col-stCol;
        
        //append to the sb
        sb.append(normalizeRow);
        sb.append(",");
        
        sb.append(normalizeCol);
        sb.append(",");
        //DFS on all adj 4 sides
        dfs(row-1,col,stRow,stCol,sb,islands);//UP
        dfs(row+1,col,stRow,stCol,sb,islands);//DOWN
        dfs(row,col-1,stRow,stCol,sb,islands);//LEFT
        dfs(row,col+1,stRow,stCol,sb,islands);//RIGHT
    }
}
