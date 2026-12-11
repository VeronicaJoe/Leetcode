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
    //Brute Force: Using PreOrder - DFS
    int cnt = 0;
    public int countNodes1(TreeNode root) 
    {
        if(root==null)
        return 0;

        cnt++;
        int left = countNodes1(root.left);
        int right = countNodes1(root.right);

        return cnt;
    }
    //Better: Using PostOrder - DFS
    public int countNodes2(TreeNode root)
    {
        if(root==null)
        return 0;

        return countNodes2(root.left)+countNodes2(root.right)+1;
    }
    //Optimal: Use complete tree property: 2^h-1=> no of nodes

    public int countNodes(TreeNode root)
    {
        if(root==null)
        return 0;

        int lh = height(root,"left");
        int rh = height(root,"right");

        if(lh==rh)
        {
            return (1<<lh)-1;//(int)Math.pow(2,lh)-1
        }

        return 1+countNodes(root.left)+countNodes(root.right);
    }
    private int height(TreeNode node,String dir)
    {
        int height = 0;
        if(node==null)
        return 0;

        while(node!=null)
        {
            height++;
            if(dir=="left")
            node = node.left;
            else
            node = node.right;
        }
        return height;
    }
}
