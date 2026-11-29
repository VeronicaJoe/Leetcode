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
 //Intuition: If height(left)-height(right)<=1 => balanced else unbalanced
class Solution {
    //Brute Force: Get left and right subtree height and find if balanced for every node
    private int height(TreeNode node)
    {
        if(node==null)
        return 0;

        int left = height(node.left);
        int right = height(node.right);

        return 1+Math.max(left,right);
    }
    public boolean isBalanced1(TreeNode root) 
    {
        if(root==null)
        return true;

        int lh = height(root.left);
        int rh = height(root.right);

        if(Math.abs(lh-rh)>1)
        return false;

        boolean checkLeft = isBalanced(root.left);
        boolean checkRight = isBalanced(root.right);

        return checkLeft&&checkRight;
    }
    //Optimal: Finding if balanced and height parallely
    public boolean isBalanced(TreeNode root) 
    {
        return (findIfBal(root)==-1)?false:true;
    }
    private int findIfBal(TreeNode node)
    {
        if(node==null)
        return 0;

        int lh = findIfBal(node.left);
        int rh = findIfBal(node.right);

        if(Math.abs(lh-rh)>1)
        return -1;

        if(lh==-1||rh==-1)
        return -1;

        return 1+Math.max(lh,rh);
    }
}
