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
    public boolean isSumProperty(Node root)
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
}
