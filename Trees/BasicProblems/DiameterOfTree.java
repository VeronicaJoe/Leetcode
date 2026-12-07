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
    //SC: O(H) TC: O(N)^2
    private int findDepth(TreeNode node)
    {
        if(node==null)
        return 0;

        int lh =findDepth(node.left);
        int rh =findDepth(node.right);

        return 1+Math.max(lh,rh);
    }
    public int diameterOfBinaryTree1(TreeNode root) 
    {
        if(root==null)
        return 0;

        int ld = findDepth(root.left);
        int rd = findDepth(root.right);

        int leftDiameter = diameterOfBinaryTree1(root.left);
        int rightDiameter = diameterOfBinaryTree1(root.right);
        return Math.max(ld+rd,Math.max(leftDiameter,rightDiameter));
    }
    //Optimal:
    //SC: O(H) TC: O(N)
    //Return + Global Answer
    //Calculate height -> return 
    //Diameter maintained -> global answer
    public int diameterOfBinaryTree(TreeNode root) 
    {
        int[] diameter = new int[1];
        height(root,diameter);
        return diameter[0];
    }
    private int height(TreeNode node,int[] diameter)
    {
        if(node==null)
        return 0;

        int lh = height(node.left,diameter);
        int rh = height(node.right,diameter);

        diameter[0]=Math.max(diameter[0],lh+rh);

        return 1+Math.max(lh,rh);
    }
}
