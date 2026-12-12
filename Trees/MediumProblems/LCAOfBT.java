/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) 
    {
        if(root==null||root==p||root==q)    
        {
            return root;
        }

        //left
        TreeNode left = lowestCommonAncestor(root.left,p,q);
        //right
        TreeNode right = lowestCommonAncestor(root.right,p,q);

        if(left!=null&&right!=null)
        {
            return root;
        }
        if(left!=null)
        return left;

        return right;
    }
}
