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
 //Cases handled:
 //             1. Integer.MIN_VALUE and not 0 becoz for eg: only 1 node with value -5 this 0 will overwrite but I need -5 as an ans
 //             2. If leftSubTree/rightSubtree return a negative value = 0
 //             3. Maintain global - maxPathSum
 //             4. Return single sided path
class Solution {
    public int maxPathSum(TreeNode root) {
        int[] maxPath = new int[1];
        maxPath[0] = Integer.MIN_VALUE;

        getPathSum(root,maxPath);
        return maxPath[0];
    }
    //Perform Postorder
    private int getPathSum(TreeNode root,int[] maxPath)
    {
        if(root==null)
        return 0;
        //Calc Math Path sum: left+curr.val+right
        int left = Math.max(0,getPathSum(root.left,maxPath));
        int right = Math.max(0,getPathSum(root.right,maxPath));

        maxPath[0] = Math.max(maxPath[0],left+root.val+right);
        //Return: single sided path
        return root.val+Math.max(left,right);
    }
}
