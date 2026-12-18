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

//NOTE: outer while checks whether the queue is empty before processing a level.
//But the if (!q.isEmpty()) checks whether the queue is empty after processing the entire level.

class Solution {
    public int amountOfTime(TreeNode root, int start) {
        if (root == null)
            return 0;
        //Step 1: Precompute child -> parent map by performing DFS/BFS
        Map<TreeNode, TreeNode> parentMap = new HashMap<>();
        getParentMap1(root, parentMap);
        //Step 2: Find the start node
        int mins = 0;
        TreeNode startNode = findStartNode(root, start);
        if (startNode == null)
            return mins;
        //Step 3: Perform BFS from start node, maintain queue and set(infected nodes)
        Queue<TreeNode> q = new LinkedList<>();
        Set<TreeNode> infected = new HashSet<>();
        q.offer(startNode);
        infected.add(startNode);
        while (!q.isEmpty()) {
            //Step 4: Perform poll based on the size
            int size = q.size();
            for(int i=0;i<size;i++)
            {
                //Step 5: Get the left, right, parent nodes for polled element
                //Step 6: If they're not infected add to queue and set
                TreeNode curr = q.poll();
                //LEFT
                if(curr.left!=null&&!infected.contains(curr.left))
                {
                    q.offer(curr.left);
                    infected.add(curr.left);
                }
                //RIGHT
                if(curr.right!=null&&!infected.contains(curr.right))
                {
                    q.offer(curr.right);
                    infected.add(curr.right);
                }
                //PARENT
                TreeNode parent = parentMap.get(curr);
                if(parent!=null&&!infected.contains(parent))
                {
                    q.offer(parent);
                    infected.add(parent);
                }
            }
            //Step 7: After each for loop(size) increment the mins
            if(!q.isEmpty())
            mins++;
        }
        return mins;
    }

    private TreeNode findStartNode(TreeNode root, int start) {
        if (root == null)
            return null;
        if (root.val == start)
            return root;

        TreeNode leftNode = findStartNode(root.left, start);
        TreeNode rightNode = findStartNode(root.right, start);

        return leftNode != null ? leftNode : rightNode;
    }

    private void getParentMap1(TreeNode root, Map<TreeNode, TreeNode> map) {
        if (root == null) {
            return;
        }

        if (root.left != null)
            map.put(root.left, root);

        if (root.right != null)
            map.put(root.right, root);

        getParentMap1(root.left, map);
        getParentMap1(root.right, map);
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
