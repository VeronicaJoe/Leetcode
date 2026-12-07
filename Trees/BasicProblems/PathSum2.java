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
    //parameterized (top down)
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) 
    {
        List<List<Integer>> res = new ArrayList<>();
        findPathSum(root,targetSum,new ArrayList<>(),res);
        return res;
    }
    private void findPathSum(TreeNode node,int target,List<Integer> list,List<List<Integer>> res)
    {
        if(node==null)
        return;

        target-=node.val;
        list.add(node.val);
        if(node.left==null&&node.right==null)
        {
            if(target==0)
            {
                res.add(new ArrayList<>(list));
            }
            //BACKTRACK
            //Leaf removal undoes the leaf's addition.
            target+=node.val;
            //undo for list/array
            list.remove(list.size()-1);
            return;
        }

        findPathSum(node.left,target,list,res);
        findPathSum(node.right,target,list,res);

        //Removal after recursive calls undoes the current non-leaf node's addition.
        list.remove(list.size()-1);
    }
}
