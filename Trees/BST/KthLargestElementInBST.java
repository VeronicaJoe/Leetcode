/* Structure of a Binary Tree Node
class Node {
    public int data;
    public Node left;
    public Node right;

    public Node(int val) {
        data = val;
        left = right = null;
    }
};*/

//Note: Inorder traversal(left-node-right) -> ASC Order
//      Reverse Inorder (right-node-left) -> DESC Order


class Solution {
    //Approach (1): Using DFS
    //TC: O(N)
    //SC: O(N)
    public int kthLargest1(Node root, int k) 
    {
        // code here
        List<Integer> list = new ArrayList<>();
        dfs(root,list,k);
        return list.get(k-1);
    }
    private void dfs(Node node,List<Integer> list,int k)
    {
        if(node==null)
        return;
        
        dfs(node.right,list,k);
        list.add(node.data);
        dfs(node.left,list,k);
    }
    //Approach (2): Using Morris Traversal
    //TC:O(N)
    //SC:0(1)
    public int kthLargest(Node root,int k)
    {
        if(root==null)
        return -1;
        
        int cnt = 0;
        int ans = -1;
        
        Node curr = root;
        
        while(curr!=null)
        {
            //Case(1): If right node is null
            //         Update ans and move left
            if(curr.right==null)
            {
                if(cnt<k)
                {
                    cnt++;
                    if(cnt==k)
                    ans = curr.data;
                }
                curr = curr.left;
            }
            //Case(2): If right subtree exists
            else
            {
                Node leftMostNode = curr.right;
                while(leftMostNode.left!=null&&leftMostNode.left!=curr)
                {
                    leftMostNode = leftMostNode.left;
                }
                
                //Already connected
                if(leftMostNode.left==curr)
                {
                    leftMostNode.left = null;
                    if(cnt<k)
                    {
                        cnt++;
                        if(cnt==k)
                        ans = curr.data;
                    }
                    curr = curr.left;
                }
                else
                {
                    leftMostNode.left = curr;
                    curr = curr.right;
                }
            }
        }
        return ans;
        
    }

}
