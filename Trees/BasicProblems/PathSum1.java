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
    //Parameter(Top-Down)
    public boolean hasPathSum(TreeNode root, int targetSum) 
    {
        if(root==null)
        return false;

        targetSum-=root.val;

        if(root.left==null&&root.right==null)
        {
            return targetSum==0;
        }    

        boolean checkLeft = hasPathSum(root.left,targetSum);
        boolean checkRight = hasPathSum(root.right,targetSum);

        return checkLeft||checkRight;
    }
}
