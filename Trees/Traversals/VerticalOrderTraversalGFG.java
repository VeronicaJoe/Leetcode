/* Structure of binary tree node
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}*/

class Solution {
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
    public ArrayList<ArrayList<Integer>> verticalOrder(Node root) {
        // code here
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        Queue<Pair> q = new LinkedList<>();//pair -> <node,hd>
        Map<Integer,ArrayList<Integer>> map = new TreeMap<>();//<hd,node.val>
        
        if(root==null)
        return res;
        
        q.offer(new Pair(root,0));
        while(!q.isEmpty())
        {
            Pair curr = q.poll();
            Node node = curr.node;
            int hd = curr.hd;
            
            map.putIfAbsent(hd,new ArrayList<>());
            map.get(hd).add(node.data);
            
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
        
        for(ArrayList<Integer> list:map.values())
        {
            res.add(list);
        }
        return res;
    }
}
