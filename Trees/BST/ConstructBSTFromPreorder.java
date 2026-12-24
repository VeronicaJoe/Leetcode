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
 //Brute Force: Insert node in a BST one by one
class Solution {
    public TreeNode bstFromPreorder1(int[] preorder) 
    {
        int n = preorder.length;
        if(n==0)
        return null;
        TreeNode root = new TreeNode(preorder[0]);
        for(int i=1;i<n;i++)
        {
            insertNode(root,preorder[i]);
        }    
        return root;
    }
    private void insertNode(TreeNode root,int val)
    {
        TreeNode newNode = new TreeNode(val);
        TreeNode curr = root;
        while(curr!=null)
        {
            //left
            if(val<curr.val)
            {
                if(curr.left==null)
                {
                    curr.left = newNode;
                    break;
                }
                curr = curr.left;
            }
            //right
            else if(val>curr.val)
            {
                if(curr.right==null)
                {
                    curr.right = newNode;
                    break;
                }
                curr = curr.right;
            }
        }
    }
    //TC:O(N^2) SC:O(N)-space taken for tree construction
    //Better: Construct BST from preorder and inorder
    // preorder = [8,5,1,7,10,12]
    // inorder = [1,5,7,8,10,12]
    int preInd = 0;
    public TreeNode bstFromPreorder2(int[] preorder) 
    {
        int n = preorder.length;
        if(n==0)
        return null;
        int[] inorder = Arrays.copyOf(preorder,n);
        Arrays.sort(inorder);
        // Create a map<val,ind> helps in finding left and right subtree from inorder
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++)
        {
            map.put(inorder[i],i);
        }
        TreeNode root = construct(preorder,inorder,0,n-1,map);//maintain a range(st,end)
        return root;
    }
    private TreeNode construct(int[] preorder,int[] inorder,int start,int end,Map<Integer,Integer> map)
    {
        //Base Case:
        if(start>end)
        return null;

        TreeNode node = new TreeNode(preorder[preInd++]);

        //get the node ind from inorder to determine start and end
        int inorderInd = map.get(node.val);

        //LEFT
        TreeNode leftSub = construct(preorder,inorder,start,inorderInd-1,map);
        if(leftSub!=null)
        {
            //attach to the node
            node.left = leftSub;
        }
        //RIGHT
        TreeNode rightSub = construct(preorder,inorder,inorderInd+1,end,map);
        if(rightSub!=null)
        {
            node.right = rightSub;
        }

        return node;
    }
    //TC = O(N)+O(N log N)+O(N)+O(N)
    //SC: O(N)+O(N)+O(H)=O(N)

    //Optimal: Maintain a upper bound
    //          Left : ub : current node's val
    //          Right : ub : parent's node val(transferred ub)
    // 
    // BST property:
    // - Left subtree values < root.val
    // - Right subtree values > root.val
    
    int ind = 0;
    public TreeNode bstFromPreorder(int[] preorder) 
    {
        int n = preorder.length;
        if(n==0)
        return null;
        TreeNode root = constructBST(preorder,Integer.MAX_VALUE);
        return root;
    }
    private TreeNode constructBST(int[] preorder,int ub)
    {
        if(ind>=preorder.length||preorder[ind]>ub)
        return null;

        TreeNode root = new TreeNode(preorder[ind++]);

        //LEFT
        root.left = constructBST(preorder,root.val);
        //RIGHT
        root.right = constructBST(preorder,ub);

        return root;
    }
}
