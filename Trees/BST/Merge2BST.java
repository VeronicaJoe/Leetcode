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
//             - Perform inorder traversal in both the trees and add to ls1 and ls2
//             - Compare the elements one by one from ls1 and ls2 and accrd add to res
class Solution1 {
    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
        List<Integer> res = new ArrayList<>();
        List<Integer> ls1 = new ArrayList<>();
        List<Integer> ls2 = new ArrayList<>();

        dfs(root1, ls1);
        dfs(root2, ls2);

        int ind1 = 0, ind2 = 0;
        while (ind1 < ls1.size() && ind2 < ls2.size()) {
            if (ls1.get(ind1) < ls2.get(ind2)) {
                res.add(ls1.get(ind1));
                ind1++;
            } else if (ls1.get(ind1) > ls2.get(ind2)) {
                res.add(ls2.get(ind2));
                ind2++;
            } else {
                res.add(ls1.get(ind1));
                res.add(ls2.get(ind2));
                ind1++;
                ind2++;
            }
        }
        //If any remaining from ls1
        while (ind1 < ls1.size()) {
            res.add(ls1.get(ind1));
            ind1++;
        }
        //If any remaining from ls2
        while (ind2 < ls2.size()) {
            res.add(ls2.get(ind2));
            ind2++;
        }
        return res;
    }

    private void dfs(TreeNode node, List<Integer> list) {
        if (node == null)
            return;

        //left
        dfs(node.left, list);
        list.add(node.val);
        //right
        dfs(node.right, list);
    }
}
// - TC: O(N + M)
// - Auxiliary SC: O(N + M)

class Solution {
    class BSTIterator {
        Stack<TreeNode> st;

        public BSTIterator(TreeNode node) {
            st = new Stack<>();
            //add the curr node
            pushAll(node);
        }

        private void pushAll(TreeNode node) {
            while (node != null) {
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
                pushAll(node.right);
                return node.val;
            }
            return -1;
        }
        public boolean hasNext()
        {
            return !st.isEmpty();
        }
        public int peek()
        {
            return st.peek().val;
        }
    }

    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) 
    {
        BSTIterator it1 = new BSTIterator(root1);
        BSTIterator it2 = new BSTIterator(root2);

        List<Integer> res = new ArrayList<>();
        while(it1.hasNext()&&it2.hasNext())
        {
            if(it1.peek()<it2.peek())
            {
                res.add(it1.next());
            }
            else if(it1.peek()>it2.peek())
            {
                res.add(it2.next());
            }
            else
            {
                res.add(it1.next());
                res.add(it2.next());
            }
        }
        while(it1.hasNext())
        {
            res.add(it1.next());
        }
        while(it2.hasNext())
        {
            res.add(it2.next());
        }
        return res;
    }
    // TC = O(N+M)
    //Auxiliary SC = O(H1+H2)
}
