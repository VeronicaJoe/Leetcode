/* Node Structure
class Node{
    int data;
    Node left, right;
    Node(int key)
    {
        data = key;
        left = right = null;
    }
}
*/

class Solution {
    //Iterative Approach: Using Level Order Traversal
    public boolean isSumProperty1(Node root)
    {
        //  code here
        if(root==null)
        return true;
        
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty())
        {
            Node curr = q.poll();
            if(curr.left==null&&curr.right==null)
            continue;
            
            int leftVal = curr.left==null?0:curr.left.data;
            int rightVal = curr.right==null?0:curr.right.data;
            int sum = leftVal+rightVal;
            
            if(sum!=curr.data)
            return false;
            
            if(curr.left!=null)
            {
                q.offer(curr.left);
            }
            if(curr.right!=null)
            {
                q.offer(curr.right);
            }
        }
        return true;
    }
    //Recursive Approach(Top-Down Approach)
    //                  1) Null Check
    //                  2) Leaf Node Check
    //                  3) Children Sum Property Check 
    //                  4) Recursively check for left and right subtree
    public boolean isSumProperty(Node root)
    {
        if(root==null)
        return true;
        
        if(root.left==null&&root.right==null)
        return true;
        
        int leftVal  = root.left==null?0:root.left.data;
        int rightVal  = root.right==null?0:root.right.data;
        
        int sum = leftVal+rightVal;
        if(sum!=root.data)
        return false;
        
        boolean leftSubtree = isSumProperty(root.left);
        boolean rightSubtree = isSumProperty(root.right);
        
        return leftSubtree&&rightSubtree;
    }
}
