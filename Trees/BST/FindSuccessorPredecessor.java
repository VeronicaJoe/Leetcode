/* Structure of a Binary Search Tree node
class Node {
    int data;
    Node left, right;
    Node(int x) {
        data = x;
        left = right = null;
    }
} */

class Solution {
    //Successor - min node from right subtree
    //Predecessor - max node from left subtree
    //TC: O(H) SC:O(H)
    Node successor = null;
    Node predecessor = null;
    public ArrayList<Node> findPreSuc(Node root, int key) 
    {
        // code here
        ArrayList<Node> list = new ArrayList<>();
        helper(root,key);
        list.add(predecessor);
        list.add(successor);
        return list;
    }
    private void helper(Node root,int key)
    {
        if(root==null)
        return;
        //predecessor - greater element < key
        if(root.data<key)
        {
            predecessor = root;
            helper(root.right,key);
        }
        //successor - lesser element > key
        else if(root.data>key)
        {
            successor = root;
            helper(root.left,key);
        }
        else
        {
            if(root.left!=null)
            predecessor = findMax(root.left);//rightmost node from left subtree
            if(root.right!=null)
            successor = findMin(root.right);//leftmost node from right subtree
        }
    }
    private Node findMax(Node node)
    {
        while(node.right!=null)
        {
            node = node.right;
        }
        return node;
    }
    private Node findMin(Node node)
    {
        while(node.left!=null)
        {
            node = node.left;
        }
        return node;
    }
}
