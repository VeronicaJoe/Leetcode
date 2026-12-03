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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) 
    {
        List<List<Integer>> res = new ArrayList<>();
        findPaths(root,targetSum,new ArrayList<>(),res);
        return res;    
    }
    private void findPaths(TreeNode node,int target,List<Integer> list,List<List<Integer>> res)
    {
        if(node==null)
        return;

        //add to list
        list.add(node.val);
        if(node.left==null&&node.right==null)
        {
            if(target==node.val)
            {

                //add to res path
                res.add(new ArrayList<>(list));
                //remove from list
                list.remove(list.size()-1);
                return;
            }
        }

        //left and right

        findPaths(node.left,target-node.val,list,res);
        findPaths(node.right,target-node.val,list,res);

        //backtrack - remove the last inserted in the list
        list.remove(list.size()-1);
    }
}
