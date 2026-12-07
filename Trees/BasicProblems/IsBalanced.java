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
    //Brute Force: Calculate height of each left and right and check if balanced
    //Balanced Check: left-right <= 1 
    private int height(TreeNode node)
    {
        if(node==null)
        return 0;

        int lh = height(node.left);
        int rh = height(node.right);

        return 1+Math.max(lh,rh);
    }
    public boolean isBalanced1(TreeNode root) 
    {
        if(root==null)
        return true;

        int leftHt = height(root.left);
        int rightHt = height(root.right);

        if(Math.abs(leftHt-rightHt)>1)
        return false;

        boolean leftBalanced = isBalanced1(root.left);
        boolean rightBalanced = isBalanced1(root.right);

        return leftBalanced&&rightBalanced;
    }
    //Optimal: Sentinal(bottom up) : Computing height and balance check simulatenously
    public boolean isBalanced(TreeNode root)
    {
        return calcHeight(root)!=-1;
    }
    private int calcHeight(TreeNode node)
    {
        if(node==null)
        return 0;

        int lh = calcHeight(node.left);
        if(lh==-1)
        return -1;
        int rh = calcHeight(node.right);
        if(rh==-1)
        return -1;
        
        if(Math.abs(lh-rh)>1)
        return -1;

        return 1+Math.max(lh,rh);
    }
}
