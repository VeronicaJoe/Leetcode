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
    //Brute Force:
    //TC: O(N)^2
    //SC: O(H)
    private boolean found(TreeNode node)
    {
        if(node==null)
        return false;

        if(node.val==1)
        return true;

        boolean checkLeft = found(node.left);
        boolean checkRight = found(node.right);

        return checkLeft||checkRight;
    }
    public TreeNode pruneTree1(TreeNode root) 
    {
        if(root==null)
        return null;
        boolean left = found(root.left);
        boolean right = found(root.right);

        if(left==false)
        {
        root.left = null;
        }
        else
        {
           TreeNode pruneLeft = pruneTree1(root.left); 
           root.left = pruneLeft;//MISTAKES: forgot to reassign
        }
        if(right==false)
        {
        root.right = null;
        }
        else
        {
            TreeNode pruneRight = pruneTree1(root.right);
            root.right = pruneRight;//MISTAKES: forgot to reassign
        }
        if(root.val==0&&root.left==null&&root.right==null)//MISTAKES: MOST IMP CHECK
        return null;
        return root;
    }
    //Optimal:
    //TC: O(N)
    //SC: O(H)
    public TreeNode pruneTree(TreeNode root) 
    {
        if(root==null)
        return null;

        root.left = pruneTree(root.left);
        root.right = pruneTree(root.right);

        if(root.val==0&&root.left==null&&root.right==null)
        return null;

        return root;
    }
}
