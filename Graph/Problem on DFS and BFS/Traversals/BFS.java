class Solution {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) 
    {
        // code here
        int size = adj.size();
        boolean[] visited = new boolean[size];
        ArrayList<Integer> res = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        
        q.offer(0);
        visited[0] = true;
        
        while(!q.isEmpty())
        {
            int curr = q.poll();
            res.add(curr);
            
            ArrayList<Integer> edges = adj.get(curr);
            for(int edge:edges)
            {
                if(!visited[edge])
                {
                q.offer(edge);
                visited[edge]=true;
                }
            }
        }
        return res;
    }
}
