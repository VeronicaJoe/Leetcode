/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if(root==null)
        return "";

        StringBuilder sb = new StringBuilder();
        Queue<TreeNode> q = new LinkedList<>();

        q.offer(root);

        while(!q.isEmpty())
        {
            TreeNode curr = q.poll();
            if(curr==null)
            {
                sb.append("#,");
                continue;
            }
            else
            {
                sb.append(curr.val);
                sb.append(",");
            }
            q.offer(curr.left);
            q.offer(curr.right);
        }
        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) 
    {
        //handle empty string
        if(data==null||data.isEmpty())
        return null;

        String[] nodes = data.split(",");
        Queue<TreeNode> q = new LinkedList<>();

        //handle null checks
        if(nodes[0].equals("#"))
        return null;

        //root node
        int rootVal = Integer.parseInt(nodes[0]);
        TreeNode root = new TreeNode(rootVal);
        q.offer(root);
        int ind = 1;
        
        while(!q.isEmpty()&&ind<nodes.length)
        {
            TreeNode curr = q.poll();
            //process left child
            String leftStrVal = nodes[ind++];
            if(!leftStrVal.equals("#"))
            {
                //parse str -> int
                int leftVal = Integer.parseInt(leftStrVal);
                //create left node
                TreeNode leftNode = new TreeNode(leftVal);
                //connect
                curr.left = leftNode;
                //add to queue
                q.offer(leftNode);
            }
            else
            {
                curr.left = null;
            }
            //process right child
            if(ind<nodes.length)
            {
            String rightStrVal = nodes[ind++];
            if(!rightStrVal.equals("#"))
            {
                //parse str -> int
                int rightVal = Integer.parseInt(rightStrVal);
                //create right node
                TreeNode rightNode = new TreeNode(rightVal);
                //connect
                curr.right = rightNode;
                //add to queue
                q.offer(rightNode);
            }
            else
            {
                curr.right = null;
            }
            }
        }
        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));
