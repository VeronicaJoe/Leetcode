class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        ArrayList<Integer> res = new ArrayList<>();
        int size = adj.size();
        boolean[] visited = new boolean[size];
        performDFS(0,visited,adj,res);
        return res;
    }
    private void performDFS(int node,boolean[] visited,ArrayList<ArrayList<Integer>> adj,ArrayList<Integer> res)
    {
        if(visited[node])
        return;
        
        visited[node] = true;
        res.add(node);
        
        //get the neighbors
        for(int neighbor:adj.get(node))
        {
            if(!visited[neighbor])
            {
                performDFS(neighbor,visited,adj,res);
            }
        }
    }
}
