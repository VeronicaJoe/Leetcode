/*
class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = null;
        this.right = null;
    }
} */

class Solution {
    //Use BFS
    class Pair
    {
        Node node;
        int hd;
        public Pair(Node node,int hd)
        {
            this.node = node;
            this.hd = hd;
        }
    }
    public ArrayList<Integer> topView(Node root) {
        // code here
        ArrayList<Integer> list = new ArrayList<>();
        Queue<Pair> q = new LinkedList<>();//pair - <node,hd>
        Map<Integer,Integer> map = new TreeMap<>();//<hd,val> hd should be unique
        
        if(root==null)
        return list;
        
        q.offer(new Pair(root,0));
        while(!q.isEmpty())
        {
            Pair curr = q.poll();
            Node node = curr.node;
            int hd = curr.hd;
            
            if(!map.containsKey(hd))
            {
                map.put(hd,node.data);
            }
            
            //left
            if(node.left!=null)
            {
                q.offer(new Pair(node.left,hd-1));
            }
            //right
            if(node.right!=null)
            {
                q.offer(new Pair(node.right,hd+1));
            }
        }
        
        for(int val:map.values())
        {
            list.add(val);
        }
        return list;
    }
}
