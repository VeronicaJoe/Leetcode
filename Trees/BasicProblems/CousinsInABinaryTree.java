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
    //Brute Force: Using BFS
    public boolean isCousins1(TreeNode root, int x, int y) 
    {
        Queue<TreeNode> q = new LinkedList<>();
        int depthX = -1,depthY = -1,parentX = -1,parentY = -1;

        int level = 0;
        if(root==null)
        return false;

        q.offer(root);
        while(!q.isEmpty())
        {
            int size = q.size();
            level++;
            for(int i=1;i<=size;i++)
            {
                TreeNode curr = q.poll();
                if(curr.left!=null)
                {
                    if(curr.left.val==x)
                    {
                        parentX = curr.val;
                        depthX = level;
                    }
                    else if(curr.left.val==y)
                    {
                        parentY = curr.val;
                        depthY = level;
                    }
                    q.offer(curr.left);
                }
                if(curr.right!=null)
                {
                    if(curr.right.val==x)
                    {
                        parentX = curr.val;
                        depthX = level;
                    }
                    else if(curr.right.val==y)
                    {
                        parentY = curr.val;
                        depthY = level;
                    }
                    q.offer(curr.right);
                }
            }
        }    

        if(parentX==-1||parentY==-1||depthX==-1||depthY==-1)
        return false;

        return (parentX!=parentY)&&(depthX==depthY);
    }
    //Optimal: Using DFS
    private int findDepth(TreeNode node,int val,int depth)
    {
        if(node==null)
        return -1;//target not found
        if(node.val==val)
        return depth;

        int lh = findDepth(node.left,val,depth+1);
        if(lh!=-1)
        return lh;
        return findDepth(node.right,val,depth+1);
    }
    private TreeNode findParent(TreeNode node,int val)
    {
        if(node==null)
        return null;

        if(node.val==val)
        return node;

        if(node.left!=null)
        {
            if(node.left.val==val)
            return node;
        }
        if(node.right!=null)
        {
            if(node.right.val==val)
            return node;
        }
        TreeNode leftChild = findParent(node.left,val);
        if(leftChild!=null)
        return leftChild;
        return findParent(node.right,val);
    }
    public boolean isCousins(TreeNode root, int x, int y) 
    {

        if(root==null)
        return false;

        int xh = findDepth(root,x,0);
        int yh = findDepth(root,y,0);

        if(xh!=yh)
        return false;

        TreeNode parentX = findParent(root,x);
        TreeNode parentY = findParent(root,y);
        if(parentX==null||parentY==null)
        return false;

        if(parentX.val==parentY.val)
        return false;

        return true;
    }
}
