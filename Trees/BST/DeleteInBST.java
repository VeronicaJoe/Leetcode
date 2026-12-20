/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public TreeNode deleteNode(TreeNode root, int key) 
    {
        if(root==null)
        return null;

        //Search left
        if(key<root.val)
        {
            root.left = deleteNode(root.left,key);
        }   
        //Search right
        else if(key>root.val)
        {
            root.right = deleteNode(root.right,key);
        }
        else
        {
            //only left child
            if(root.right==null)
            return root.left;
            //only right child
            if(root.left==null)
            return root.right;

            //both children
            //either get the leftMost node from right subtree(min) - successor and predecessor in binary search tree / rightMost node from left subtree(max) - predecessor

            //Predecessor:
            TreeNode predecessor = findPredecessor(root.left);
            root.val = predecessor.val;
            root.left = deleteNode(root.left,predecessor.val);//update left subtree

            // //Successor:
            // TreeNode successor = findSuccessor(root.right);
            // root.val = successor.val;
            // root.right = deleteNode(root.right,successor.val);

        }
        return root;
    }
    private TreeNode findPredecessor(TreeNode node)
    {
        while(node.right!=null)
        {
            node = node.right;
        }
        return node;
    }
    private TreeNode findSuccessor(TreeNode node)
    {
        while(node.left!=null)
        {
            node = node.left;
        }
        return node;
    }
}
