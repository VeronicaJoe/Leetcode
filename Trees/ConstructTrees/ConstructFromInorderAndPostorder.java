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
    int postInd = -1;
    public TreeNode buildTree(int[] inorder, int[] postorder) 
    {
        int n = postorder.length;
        postInd = n-1;
        if(inorder.length==0&&postorder.length==0)
        return null;
        //Step 1: map<value,ind> of inorder
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++)
        {
            map.put(inorder[i],i);
        }
        TreeNode root = construct(inorder,postorder,0,n-1,map);
        return root;
    }
    private TreeNode construct(int[] inorder,int[] postorder,int start,int end,Map<Integer,Integer> map)
    {
        if(start>end)
        return null;

        //1. Traverse the postorder from right -> left
        int val = postorder[postInd];
        TreeNode root = new TreeNode(val);
        //2. Get the ind from inorder using map to get the left and right subtree
        int inorderInd = map.get(val);
        postInd--;
        //3. Recurse right and then left subtree since we are traversing postorder from right to left
        //4. Attach the nodes
        TreeNode rightSubtree = construct(inorder,postorder,inorderInd+1,end,map);
        if(rightSubtree!=null)
        {
            root.right = rightSubtree;
        }
        TreeNode leftSubtree = construct(inorder,postorder,start,inorderInd-1,map);
        if(leftSubtree!=null)
        {
            root.left = leftSubtree;
        }
        return root;
    }
}
