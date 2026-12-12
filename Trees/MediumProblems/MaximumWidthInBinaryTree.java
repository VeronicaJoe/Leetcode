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
    //Intuition:
    //          left nodes: 2*ind+1
    //          right nodes: 2*ind+2
    //          width = rightMostIndex-leftMostIndex+1
    //          maxWidth = Math.max(width,maxWidth)
    //          Store <node,ind>
    class Pair
    {
        TreeNode node;
        int ind;
        public Pair(TreeNode node,int ind)
        {
            this.node = node;
            this.ind = ind;
        }
    }
    public int widthOfBinaryTree(TreeNode root) 
    {
        Queue<Pair> q = new LinkedList<>();
        if(root==null)
        return 0;

        q.offer(new Pair(root,0));
        int maxWidth = Integer.MIN_VALUE;

        while(!q.isEmpty())
        {
            //normalize index - to overcome integer overflow
            int size = q.size();
            int minInd = q.peek().ind;
            int first=0,last=0;
            for(int i=0;i<size;i++)
            {
                Pair curr = q.poll();
                TreeNode node = curr.node;
                int index = curr.ind-minInd;

                //first node
                if(i==0)
                {
                    first = index;
                }
                //last node
                if(i==size-1)
                {
                    last = index;
                }
                //add left node -> q
                if(node.left!=null)
                {
                    q.offer(new Pair(node.left,2*index+1));
                }
                //add right node -> q
                if(node.right!=null)
                {
                    q.offer(new Pair(node.right,2*index+2));
                }
            }
            maxWidth = Math.max(maxWidth,last-first+1);
        }
        return maxWidth;
    }
}
