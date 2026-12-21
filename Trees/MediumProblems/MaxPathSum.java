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
 //Approach: Using DFS
 //          Maintain maxi = maxLeft+root+maxRight
 //          Return => single sided path root+max(l,r)
class Solution {
    public int maxPathSum(TreeNode root)
    {
        int[] maxi = new int[1];
        maxi[0] = Integer.MIN_VALUE;
        dfs(root,maxi);
        return maxi[0];    
    }
    private int dfs(TreeNode root,int[] maxi)
    {
        if(root==null)
        return 0;

        // If a subtree contributes a negative sum, we ignore it.
        int left = Math.max(0,dfs(root.left,maxi));
        int right = Math.max(0,dfs(root.right,maxi));

        maxi[0] = Math.max(maxi[0],left+root.val+right);

        return root.val+Math.max(left,right);
    }
    // - TC: O(N)
    // - SC: O(H)
}
