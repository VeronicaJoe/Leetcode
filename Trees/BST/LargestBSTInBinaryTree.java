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
 //Brute Force: 
 //             -> Peform inorder traversal
 //             -> For each node check whether its a valid BST(subtree)
 //             -> If valid BST - add those root nodes to a list
 //             -> Traverse through each valid BST and compute the sum
 //             -> Obtain the maxsum
 //             -> Edge Case: ll values are negatives. Return 0.
class Solution {
    public int maxSumBST1(TreeNode root) 
    {
        if(root==null)   
        return 0;

        List<TreeNode> validBST = new ArrayList<>();
        inorder(root,validBST);
        int maxSum = 0;
        for(TreeNode validNode:validBST)
        {
            maxSum = Math.max(maxSum,getSum1(validNode));
        }
        return maxSum;
    }
    private void inorder(TreeNode root,List<TreeNode> validBST)
    {
        if(root==null)
        return;

        inorder(root.left,validBST);
        if(isBST(root,Integer.MIN_VALUE,Integer.MAX_VALUE))
        validBST.add(root);
        inorder(root.right,validBST);
    }
    private boolean isBST(TreeNode root,int min,int max)
    {
        if(root==null)
        return true;

        if(min>=root.val||max<=root.val)
        return false;

        return isBST(root.left,min,root.val)&&isBST(root.right,root.val,max);
    }
    private int getSum1(TreeNode root)
    {
        if(root==null)
        return 0;

        int leftSum=getSum1(root.left);
        int rightSum=getSum1(root.right);

        return leftSum+root.val+rightSum;
    }
    private void getSum(TreeNode node,int[] sum)
    {
        if(node==null)
        return;

        getSum(node.left,sum);
        sum[0]+=node.val;
        getSum(node.right,sum);
    }
    //Optimal:
    //         Instead of validating for every node whether its a BST or not
    //         Perform Postorder traversal(left-right-root)
    //         Return sufficient info to decide whether its a BST or not and then calc the sum and obtain the maxSum
    //          Maintain [sum,min,max]
    //          Check: left.max<root.val<right.min
    //                  If true: calc the sum, newMin, newMax and update maxSum and return the values
    //                  If false: [0,-infinity,+infinity] - always false never a BST
    //          If null node:
    //                      [0,+infinity,-infinity]

    class Info
    {
        int sum;
        int min;
        int max;
        public Info(int sum,int min,int max)
        {
            this.sum = sum;
            this.min = min;
            this.max = max;
        }
    }
    public int maxSumBST(TreeNode root) 
    {
        int[] maxSum = new int[1];
        findMaxSum(root,maxSum);
        return maxSum[0];
    }
    private Info findMaxSum(TreeNode root,int[] maxSum)
    {
        //Null Check
        if(root==null)
        return new Info(0,Integer.MAX_VALUE,Integer.MIN_VALUE);

        //Postorder: left-right-root
        Info left = findMaxSum(root.left,maxSum);
        Info right = findMaxSum(root.right,maxSum);

        //BST Check
        //BST:
        //      sum,newMin,newMax and keep recalc thr maxSum
        if(left.max<root.val&&root.val<right.min)
        {
            int sum = left.sum+root.val+right.sum;
            maxSum[0] = Math.max(maxSum[0],sum);
            int newMin = Math.min(left.min,root.val);
            int newMax = Math.max(right.max,root.val);

            return new Info(sum,newMin,newMax);
        }
        //Not a BST
        return new Info(0,Integer.MIN_VALUE,Integer.MAX_VALUE);
    }
}
