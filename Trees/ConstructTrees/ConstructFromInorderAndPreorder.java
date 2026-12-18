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
    //Steps:
    //      Create a map<value,ind> for inorder - so that we get the ind of node from pre in inorder easily
    //      Get the root from preorder , maintain preInd globally
    //      Get the inorder index of the preorder node
    //      Create a node for the root 
    //      Increment the preInd
    //      Recursively traverse leftSub(start,inorderInd-1)
    //      Recursively traverse rigthSub(inorderInd+1,end)
    //      Attach them to root and return
    //      If start>end - return null (base case)
    int preInd = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) 
    {
        //1. Create a map<value,ind> for inorder 
        Map<Integer,Integer> inorderMap = new HashMap<>();
        for(int i=0;i<inorder.length;i++)
        {
            inorderMap.put(inorder[i],i);
        }   
        if(preorder.length==0&&inorder.length==0)
        return null;

        TreeNode res = construct(preorder,inorder,0,inorder.length-1,inorderMap);
        return res;
    }
    private TreeNode construct(int[] preorder,int[] inorder,int start,int end,Map<Integer,Integer> map)
    {
        if(start>end)
        return null;

        // Get the root from preorder , maintain preInd globally
        int val = preorder[preInd];
        TreeNode root = new TreeNode(val);
        // Get the inorder index of the preorder node
        int inorderInd = map.get(val);
        preInd++;

        // Recursively traverse leftSub(start,inorderInd-1)
        TreeNode leftSubtree = construct(preorder,inorder,start,inorderInd-1,map);
        if(leftSubtree!=null)
        {
            root.left = leftSubtree;
        }
        // Recursively traverse rigthSub(inorderInd+1,end)
        TreeNode rightSubtree = construct(preorder,inorder,inorderInd+1,end,map);
        if(rightSubtree!=null)
        {
            root.right = rightSubtree;
        }

        return root;
    }
}
