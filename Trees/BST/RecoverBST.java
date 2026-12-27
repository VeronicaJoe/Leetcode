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
    //Brute Force:
    //Inorder: [3,2,1]
    // [1,3,2,4]
    //Sort: [1,2,3]
    //Update the values in the tree based on the sorted values in the list by performing another inorder
    public void recoverTree1(TreeNode root) 
    {
        List<Integer> inorderList = new ArrayList<>();
        dfs(root,inorderList); 
        Collections.sort(inorderList);

        recoverHelper(root,inorderList);

    }
    int ind = 0;
    private void recoverHelper(TreeNode root,List<Integer> list)
    {
        if(root==null)
        return;

        recoverHelper(root.left,list);
        root.val = list.get(ind);
        ind++;
        recoverHelper(root.right,list);        
    }
    private void dfs(TreeNode node,List<Integer> inorderList)
    {
        if(node==null)
        return;

        dfs(node.left,inorderList);
        inorderList.add(node.val);
        dfs(node.right,inorderList);        
    }
    //Brute Force:
    //            Maintain 2 ptrs(node1, node2) - unmatched nodes to be swapped
    //            Get the inorder list and sort it
    //            Compare the node values with the sorted list by performing inorder
    //            If unmatched nodes found, mark the pts
    //            Once the 2 ptr found, swap their values
    int i = 0;
    TreeNode node1=null,node2=null;
    public void recoverTree2(TreeNode root)
    {
        List<Integer> list = new ArrayList<>();
        inorder(root,list);
        Collections.sort(list);
        //compare tree with sorted list
        compare(root,list);

        if(node1!=null&&node2!=null)
        {
        //swap
        int temp = node1.val;
        node1.val = node2.val;
        node2.val = temp;
        }
    }   
    private void inorder(TreeNode root,List<Integer> list)
    {
        if(root==null)
        return;

        inorder(root.left,list);
        list.add(root.val);
        inorder(root.right,list);
    }  
    private void compare(TreeNode root,List<Integer> list)
    {
        if(root==null)
        return;

        compare(root.left,list);
        //unmatched
        if(root.val!=list.get(i))
        {
            if(node1==null)
            {
                node1 = root;
            }
            else 
            {
                node2 = root;
            }
        }
        i++;
        compare(root.right,list);
    }

    //Optimal: Using 3 ptrs(first,mid,last)
    //         If(curr<=prev) - mark them
    //         Case(a): If nodes are adjacent 
    //                  first = prev; mid = curr
    //                  swap(first,mid)
    //         Case(b): If nodes are not adjacent
    //                  first = prev; mid = curr; if first!=null -> last = curr
    //                  swap(first,last)

    TreeNode prev = null;
    TreeNode first = null, mid = null, last = null;
    public void recoverTree(TreeNode root)
    {
        if(root==null)
        return;

        compare(root);
        // Case(a): If nodes are adjacent 
        if(last==null)
        {
            swap(first,mid);
        }
        // Case(b): If nodes are not adjacent
        else
        {
            swap(first,last);
        }
    }
    private void swap(TreeNode node1,TreeNode node2)
    {
        int temp = node1.val;
        node1.val = node2.val;
        node2.val = temp;
    }
    private void compare(TreeNode root)
    {
        if(root==null)
        return;

        compare(root.left);
        if(prev!=null&&root.val<=prev.val)
        {
            if(first==null)
            {
                first = prev;
                mid = root;
            }
            else
            {
                last = root;
            }
        }
        prev = root;
        compare(root.right);
    }

}
