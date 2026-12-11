/* Structure of Binary Tree Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = this.right = null;
    }
}*/
//DFS: Preorder
//Maintain: list and level
class Solution {
    public ArrayList<Integer> leftView(Node root) {
        // code here
        ArrayList<Integer> res = new ArrayList<>();
        dfs(root,0,res);
        return res;
    }
    private void dfs(Node node,int level,ArrayList<Integer> list)
    {
        if(node==null)
        return;
        
        if(level==list.size())
        {
            list.add(node.data);
        }
        
        dfs(node.left,level+1,list);
        dfs(node.right,level+1,list);
    }
}
