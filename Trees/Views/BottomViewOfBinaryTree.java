/*
Definition for Node
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;

    }
}
*/

class Solution {
    //Use BFS:
    //          Maintain: Queue<Pair> -> node,hd
    //                    TreeMap -> ordered+unique
    //                    Get the last values (bottom-most) from each HD level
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
    public ArrayList<Integer> bottomView(Node root) {
        // code here
        ArrayList<Integer> list = new ArrayList<>();
        Queue<Pair> q = new LinkedList<>();
        Map<Integer,Integer> map = new TreeMap<>();//hd,node.val
        
        if(root==null)
        return list;
        
        q.offer(new Pair(root,0));
        while(!q.isEmpty())
        {
            Pair curr = q.poll();
            Node node = curr.node;
            int hd = curr.hd;
            
            //keep updating to get the bottom-most values
            map.put(hd,node.data);
            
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
