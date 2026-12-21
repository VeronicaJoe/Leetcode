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
 //Brute Force: Recursive Inorder
 //             Maintaining a list, next ind
 //             Perform inorder traversal - add to list
 //             next() - return the element from list using next and next++
 //             hasNext() - if next(0,n-1)-true else false
class BSTIterator1 {
    List<Integer> list;
    int next;
    public BSTIterator1(TreeNode root) 
    {
        list = new ArrayList<>();
        dfs(root);
        next = 0;    
    }
    private void dfs(TreeNode node)
    {
        if(node==null)
        return;

        dfs(node.left);
        list.add(node.val);
        dfs(node.right);
    }
    public int next() 
    {
        if(hasNext())
        {
            return list.get(next++);
        }   
        return -1; 
    }
    
    public boolean hasNext()
    {
        return (next>=0&&next<list.size())?true:false;    
    }
}

//Optimal: Iterative Inorder
class BSTIterator {
    Stack<TreeNode> st;
    public BSTIterator(TreeNode root) 
    {
        st = new Stack<>();
        pushAll(root);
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
        TreeNode nextNode = st.pop();
        if(nextNode.right!=null)
        {
            pushAll(nextNode.right);
        }
        return nextNode.val;
    }
    
    public boolean hasNext()
    {
        return !st.isEmpty();
    }
}
/**
 * Your BSTIterator object will be instantiated and called as such:
 * BSTIterator obj = new BSTIterator(root);
 * int param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */
