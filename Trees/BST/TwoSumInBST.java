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
 //Brute Force: Using Inorder Traversal + 2 Ptr approach
class Solution {
    public boolean findTarget1(TreeNode root, int k) 
    {
        List<Integer> list = new ArrayList<>();
        //Inorder -> ASC Order 
        dfs(root,list);   

        //2 Pointer approach
        int left = 0, right = list.size()-1;
        while(left<right)
        {
            int sum = list.get(left)+list.get(right);
            if(sum<k)
            {
                left++;
            }
            else if(sum>k)
            {
                right--;
            }
            else
            {
                return true;
            }
        }
        return false;
    }
    private void dfs(TreeNode node,List<Integer> list)
    {
        if(node==null)
        return;

        //left
        dfs(node.left,list);
        list.add(node.val);
        //right
        dfs(node.right,list);
    }
    //Optimal: Using BST Iterator - next() and before()
    public boolean findTarget(TreeNode root, int k) 
    {
        BSTIterator it = new BSTIterator(root);
        ReverseBSTIterator revIt = new ReverseBSTIterator(root);

        int left=it.next();
        int right=revIt.before();
        while(left<right)
        {
            int sum = left+right;
            if(sum<k)
            {
                if(!it.hasNext())
                return false;
                left = it.next();
            }
            else if(sum>k)
            {
                if(!revIt.hasBefore())
                return false;
                right = revIt.before();            
            }
            else
            {
                return true;
            }
        }
        return false;
    }
    class BSTIterator
    {
        Stack<TreeNode> st;
        public BSTIterator(TreeNode node)
        {
            st = new Stack<>();
            pushAll(node);
        }
        private void pushAll(TreeNode node)
        {
            while(node!=null)
            {
                st.push(node);
                node = node.left;
            }
        }
        public int next()
        {
            if(hasNext())
            {
                TreeNode node = st.pop();
                if(node.right!=null)
                {
                    pushAll(node.right);
                }
                return node.val;
            }
            return -1;
        }
        public boolean hasNext()
        {
            return !st.isEmpty();
        }
    }
    class ReverseBSTIterator
    {
        Stack<TreeNode> st;
        public ReverseBSTIterator(TreeNode node)
        {
            st = new Stack<>();
            pushAll(node);
        }
        private void pushAll(TreeNode node)
        {
            while(node!=null)
            {
                st.push(node);
                node = node.right;
            }
        }
        public int before()
        {
            if(hasBefore())
            {
                TreeNode node = st.pop();
                if(node.left!=null)
                {
                    pushAll(node.left);
                }
                return node.val;
            }
            return -1;
        }
        public boolean hasBefore()
        {
            return !st.isEmpty();
        }
    }
}
