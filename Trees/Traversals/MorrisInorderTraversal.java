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
    //Morris Traversal
    //              1)If left node is null:
    //                Process the curr node and move to right
    //              2)If left node!=null:
    //                Get the rightmost node from the left subtree
    //                If that node is not connected to curr node:
    //                      then connect and then move curr to left
    //                If the node is already connected to curr node(left is done):
    //                      remove the connection and add the curr to list and move curr to right

    public List<Integer> inorderTraversal(TreeNode root)
    {
        List<Integer> list = new ArrayList<>();
        TreeNode curr = root;

        while(curr!=null)
        {
            //Case (1):If left node is null
            if(curr.left==null)
            {
                list.add(curr.val);
                curr = curr.right;
            }
            //Case (2):I left node is not null
            else
            {
                //Get the rightmost node from the left subtree
                TreeNode prev = curr.left;
                while(prev.right!=null&&prev.right!=curr)
                {
                    prev = prev.right;
                }
                //If that node is not connected to curr node
                if(prev.right==null)
                {
                    prev.right = curr;
                    curr = curr.left;
                }
                //If the node is already connected to curr node(left is done)
                else
                {
                    prev.right = null;
                    list.add(curr.val);
                    curr = curr.right;
                }
            }
        }
        return list;
    }
}
