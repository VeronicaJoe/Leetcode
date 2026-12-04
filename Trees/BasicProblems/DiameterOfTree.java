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
    //Brute Force: For each node find lh and rh
    //              Max(sum(lh+rh))
    int diameter = 0;
    public int diameterOfBinaryTree1(TreeNode root) 
    {
        findHeight(root);
        return diameter;
    }
    private int findHeight(TreeNode node)
    {
        if(node==null)
        {
            return 0;
        }
        int lh = findHeight(node.left);
        int rh = findHeight(node.right);

        diameter = Math.max(diameter,lh+rh);
        return 1+Math.max(lh,rh);
    }
    //TC: O(NXN) 
    //SC: O(H) - height of tree - recursive stack
    public int diameterOfBinaryTree(TreeNode root) 
    {
        int[] diameter = new int[1];
        diameter[0] = 0;
        calculateHeight(root,diameter);
        return diameter[0];
    }
    private int calculateHeight(TreeNode node,int[] diameter)
    {
        if(node==null)
        {
            return 0;
        }

        int lh = calculateHeight(node.left,diameter);
        int rh = calculateHeight(node.right,diameter);

        diameter[0]=Math.max(diameter[0],lh+rh);
        return 1+Math.max(lh,rh);
    }

}
