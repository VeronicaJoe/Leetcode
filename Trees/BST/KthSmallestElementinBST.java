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
    public int kthSmallest(TreeNode root, int k) {
        return morris(root, k);
    }

    private int morris(TreeNode node, int k) {
        if (node == null)
            return -1;

        int cnt = 0;
        int ans = -1;

        TreeNode curr = node;

        while (curr != null) {

            // Case 1: No left subtree
            if (curr.left == null) {

                if (cnt < k) {
                    cnt++;
                    if (cnt == k)
                        ans = curr.val;
                }

                curr = curr.right;
            }

            // Case 2: Left subtree exists
            else {
                // Find rightmost node in left subtree
                TreeNode rightMostNode = curr.left;

                while (rightMostNode.right != null &&
                       rightMostNode.right != curr) {
                    rightMostNode = rightMostNode.right;
                }

                // Thread already exists: remove it
                if (rightMostNode.right == curr) {
                    rightMostNode.right = null;

                    if (cnt < k) {
                        cnt++;
                        if (cnt == k)
                            ans = curr.val;
                    }

                    curr = curr.right;
                }

                // Create temporary thread
                else {
                    rightMostNode.right = curr;
                    curr = curr.left;
                }
            }
        }

        return ans;
    }
        private void dfs(TreeNode node, List<Integer> list, int k) {
        if (node == null)
            return;

        if (list.size() == k)
            return;

        dfs(node.left, list, k);
        list.add(node.val);
        dfs(node.right, list, k);
    }
}
