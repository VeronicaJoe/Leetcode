/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        List<Integer> list = new ArrayList<>();
        if (root == null)
            return list;
        //Step 1: To precompute the child->parent map - Perform BFS
        Map<TreeNode, TreeNode> parentMap = new HashMap<>();
        getParentMap(root, parentMap);
        //Step 2: Perform BFS from given target node and also maintain a visited list/set
        Queue<TreeNode> q = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();
        q.offer(target);
        visited.add(target);
        while (!q.isEmpty()&&k>0) {
            int size = q.size();
            //NOTE: When k==0 break and get all the nodes from the queue -> nodes at k dist from target
            for (int i = 0; i < size; i++) {
                //Step 3: Get the left , right and parent node(from map)
                //Step 4: If not visited add to queue and set
                //Step 5: Perform poll from queue based on the queue size
                TreeNode curr = q.poll();
                //LEFT
                if(curr.left!=null&&!visited.contains(curr.left))
                {
                    q.offer(curr.left);
                    visited.add(curr.left);
                }
                //RIGHT
                if(curr.right!=null&&!visited.contains(curr.right))
                {
                    q.offer(curr.right);
                    visited.add(curr.right);
                }
                //PARENT
                TreeNode parent = parentMap.get(curr);
                if(parent!=null&&!visited.contains(parent))
                {
                    q.offer(parent);
                    visited.add(parent);
                }                 
            }
            //Step 6: Decrement the k everytime for loop(size) is done
            k--;
        }
        if(q.isEmpty())
        return list;

        while(!q.isEmpty())
        {
            TreeNode node = q.poll();
            list.add(node.val);
        }
        return list;
    }

    private void getParentMap(TreeNode root, Map<TreeNode, TreeNode> map) {
        if (root == null)
            return;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        map.put(root, null);
        while (!q.isEmpty()) {
            TreeNode parent = q.poll();
            if (parent.left != null) {
                q.offer(parent.left);
                map.put(parent.left, parent);
            }
            if (parent.right != null) {
                q.offer(parent.right);
                map.put(parent.right, parent);
            }
        }
    }
}
