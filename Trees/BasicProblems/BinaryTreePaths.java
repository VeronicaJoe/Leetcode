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
    public List<String> binaryTreePaths(TreeNode root) 
    {
        List<String> res = new ArrayList<>();
        findPaths(root,new StringBuilder(),res);
        return res;    
    }
    private void findPaths(TreeNode node,StringBuilder sb,List<String> res)
    {
        if(node==null)
        return;

        int oldLength = sb.length();
        if(oldLength>0)
        {
            sb.append("->");
        }

        sb.append(node.val);

        if(node.left==null&&node.right==null)
        {
            res.add(String.valueOf(sb));
        }
        else
        {
            findPaths(node.left,sb,res);
            findPaths(node.right,sb,res);
        }

        sb.setLength(oldLength);
    }
}
