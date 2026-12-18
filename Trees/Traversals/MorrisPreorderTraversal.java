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
    public List<Integer> preorderTraversal1(TreeNode root) 
    {
        List<Integer> res = new ArrayList<>();
        traverse(root,res);
        return res;    
    }
    private void traverse(TreeNode node,List<Integer> res)
    {
        if(node==null)
        return;

        //root -> left -> right
        res.add(node.val);
        traverse(node.left,res);
        traverse(node.right,res);
    }
    //Iterative: root - left - right
    //DS: Stack: root - right - left (becoz LIFO unline Queue)
    public List<Integer> preorderTraversal2(TreeNode root)
    {
        List<Integer> list = new ArrayList<>();
        Deque<TreeNode> st = new ArrayDeque<>();

        if(root==null)
        return list;

        st.push(root);
        while(!st.isEmpty())
        {
            TreeNode curr = st.pop();
            list.add(curr.val);
            if(curr.right!=null)
            {
                st.push(curr.right);
            }
            if(curr.left!=null)
            {
                st.push(curr.left);
            }
        }
        return list;
    } 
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
