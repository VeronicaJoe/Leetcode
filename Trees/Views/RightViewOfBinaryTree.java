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
    //DFS: maintain list and level 
    //     reverse pre-order: root-right-left
    public List<Integer> rightSideView(TreeNode root) 
    {
        List<Integer> res = new ArrayList<>();
        dfs(root,0,res);
        return res;    
    }
    private void dfs(TreeNode node,int level,List<Integer> list)
    {
        if(node==null)
        return;

        if(level==list.size())
        {
            list.add(node.val);
        }
        dfs(node.right,level+1,list);
        dfs(node.left,level+1,list);
    }
}
