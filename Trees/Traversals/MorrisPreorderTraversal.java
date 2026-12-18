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
    //Morris Traversal:
    //                  If left node is null: add the curr to list and move to right
    //                  Else:
    //                       Before moving to left , have prev and move to the rightmost node in the leftsubtree
    //                       If that node is not connected to curr, connect it , add node to list and move to left
    //                       If that node is already connected to curr, remove connection, move to right
    public List<Integer> preorderTraversal(TreeNode root)
    {
        List<Integer> list = new ArrayList<>();
        TreeNode curr = root;
        while(curr!=null)
        {
            // If left node is null: add the curr to list and move to right
            if(curr.left==null)
            {
                list.add(curr.val);
                curr = curr.right;
            }
            else
            {
                // Before moving to left , have prev and move to the rightmost node in the leftsubtree
                TreeNode prev = curr.left;
                while(prev.right!=null&&prev.right!=curr)
                {
                    prev = prev.right;
                }
                // If that node is not connected to curr, connect it , add node to list and move to left
                if(prev.right==null)
                {
                    prev.right = curr;
                    list.add(curr.val);
                    curr = curr.left;
                }
                // If that node is already connected to curr, remove connection, move to right
                else
                {
                    prev.right = null;
                    curr = curr.right;
                }
            }
        }
        return list;
    }
}
