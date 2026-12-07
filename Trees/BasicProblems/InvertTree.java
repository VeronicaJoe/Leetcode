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
    //Bottom - Up(return - same root)
    public TreeNode invertTree(TreeNode root) 
    {
        if(root==null)
        return null;

        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        invertTree(root.left);
        invertTree(root.right);

        return root;
    }
    //p and q local copies so it doesnt change the original nodes
    //Java passes the reference by value.
    // private void swap(TreeNode p,TreeNode q)
    // {
    //     TreeNode temp = p;
    //     p = q;
    //     q = temp;
    // }
}
