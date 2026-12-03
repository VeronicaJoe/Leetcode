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
 //Brute Force: For each node find lh and rh 
 //             And if(abs(lh-rh)<=1) => balanced 
 //             Checked if balanced for left child and right child
class Solution {
    private int height(TreeNode node)
    {
        if(node==null)
        {
            return 0;
        }
        int lh = height(node.left);
        int rh = height(node.right);

        return 1+Math.max(lh,rh);//1-> curr node
    }
    public boolean isBalanced1(TreeNode root) 
    {
        if(root==null)
        return true;

        //find lh
        int lh = height(root.left);
        //find rh
        int rh = height(root.right);

        if(Math.abs(lh-rh)>1)
        return false;

        //check if balanced for left child
        boolean leftBal = isBalanced(root.left);
        //check if balanced for right child
        boolean rightBal = isBalanced(root.right);
        return leftBal&&rightBal;
    }
    //TC: O(N^2) SC:O(N)
    //Optimal : Calculating Height along with checking if balanced or not
    public boolean isBalanced(TreeNode root) 
    {
        int balancedHeight = checkBal(root);
        return balancedHeight==-1?false:true;
    }
    private int checkBal(TreeNode node)
    {
        if(node==null)
        return 0;

        int lh = checkBal(node.left);
        int rh = checkBal(node.right);

        if(Math.abs(lh-rh)>1)
        return -1;

        if(lh==-1||rh==-1)
        return -1;

        return 1+Math.max(lh,rh);
    }
    //TC:O(N) SC:O(N)
}
