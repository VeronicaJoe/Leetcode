/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    //Using DFS:
    public TreeNode lowestCommonAncestor1(TreeNode root, TreeNode p, TreeNode q) 
    {
        if(root==null||root==p||root==q)
        return root;

        //both left
        if(p.val<root.val&&q.val<root.val)
        {
            return lowestCommonAncestor1(root.left,p,q);
        }    
        //both right
        if(p.val>root.val&&q.val>root.val)
        {
            return lowestCommonAncestor1(root.right,p,q);
        }
        //if one is in left and one is in right , return the root node from that subtree
        return root;
    }
    //TC: O(N) SC:O(H)
    //Using a while loop:
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) 
    {
        if(root==null)
        return null;

        TreeNode curr = root;
        while(curr!=null)
        {
            //both left
            if(p.val<curr.val&&q.val<curr.val)
            {
                curr = curr.left;
            }
            //both right
            else if(p.val>curr.val&&q.val>curr.val)
            {
                curr = curr.right;
            }
            //if one is in left and one is in right , return the root node from that subtree
            else
            {
                return curr;
            }
        }
        return null;
    }
    //TC:O(H) SC:O(1)
}
