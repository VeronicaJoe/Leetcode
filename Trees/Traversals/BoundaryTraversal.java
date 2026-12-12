/* Structure of a Binary Tree node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
} */

class Solution {
    private boolean isLeaf(Node node)
    {
        return node.left==null&&node.right==null;
    }
    //Traversal:
    //          Root
    //          Left Boundary(no leaf nodes)
    //          Leaf Nodes
    //          Right Boundary(no leaf nodes) - reverse using stack
    public ArrayList<Integer> boundaryTraversal(Node root) {
        // code here
        ArrayList<Integer> res = new ArrayList<>();
        if(root==null)
        return res;
        
        if(!isLeaf(root))
        res.add(root.data);
        
        addLeftBoundary(root.left,res);
        addLeaf(root,res);
        addRightBoundary(root.right,res);
        
        return res;
    }
    private void addLeftBoundary(Node node,ArrayList<Integer> res)
    {
        if(node==null)
        return;
        
        while(node!=null)
        {
            if(!isLeaf(node))
            res.add(node.data);
            
            if(node.left!=null)
            {
                node = node.left;
            }
            else
            {
                node = node.right;
            }
        }
    }
    private void addRightBoundary(Node node,ArrayList<Integer> res)
    {
        if(node==null)
        return;
        Stack<Integer> st = new Stack<>();
        while(node!=null)
        {
            if(!isLeaf(node))
            st.push(node.data);
            
            if(node.right!=null)
            {
                node = node.right;
            }
            else
            {
                node = node.left;
            }
        }
        while(!st.isEmpty())
        {
            res.add(st.pop());
        }
    }
    private void addLeaf(Node node,ArrayList<Integer> res)
    {
        if(node==null)
        return;
        
        if(isLeaf(node))
        {
        res.add(node.data);
        return;
        }
        
        addLeaf(node.left,res);
        addLeaf(node.right,res);
    }
}
